package com.faber.api.disk.store.biz;

import com.faber.api.base.admin.biz.FilePreviewTicketBiz;
import com.faber.api.base.admin.vo.ret.FilePreviewTicketRetVo;
import com.faber.api.disk.store.entity.StoreFile;
import com.faber.core.context.BaseContextHandler;
import com.faber.core.context.TenantContext;
import com.faber.core.exception.BuzzException;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StoreFilePreviewTest {
    final StoreFileBiz biz = spy(new StoreFileBiz());
    final FilePreviewTicketBiz tickets = mock(FilePreviewTicketBiz.class);
    final StoreFile file = new StoreFile();

    @BeforeEach
    void setup() {
        TenantContext.setTenantId("t");
        file.setTenantId("t");
        file.setFileId("latest");
        file.setDir(false);
        doReturn(file).when(biz).requireAccessible(23);
        biz.filePreviewTicketBiz = tickets;
        when(tickets.createTicket("latest")).thenReturn(new FilePreviewTicketRetVo("once", 123L));
    }

    @AfterEach
    void clear() {
        BaseContextHandler.remove();
    }

    @Test
    void onlyPreviewUsesDiskBoundExchange() {
        biz.createPreviewResource(23);
        verify(tickets).exchangeDiskPreview("once", 23, null);
        biz.createPreviewResource(23, "standalone");
        verify(tickets).exchangeDiskPreview("once", 23, "standalone");
        clearInvocations(tickets);
        biz.createAccessResource(23);
        verify(tickets).createTicket("latest");
        verify(tickets).exchangeTicket("once");
        verifyNoMoreInteractions(tickets);
    }

    @Test
    void directoryMissingFileAndDeniedBucketCannotCreateTickets() {
        file.setDir(true);
        assertThrows(BuzzException.class, () -> biz.createPreviewResource(23));
        file.setDir(false);
        file.setFileId(null);
        assertThrows(BuzzException.class, () -> biz.createPreviewResource(23));
        doThrow(new BuzzException("无权访问")).when(biz).requireAccessible(23);
        assertThrows(BuzzException.class, () -> biz.createPreviewResource(23));
        assertThrows(BuzzException.class, () -> biz.createPreviewResource(23, "standalone"));
        verifyNoInteractions(tickets);
    }

    @Test
    void previousVersionAndCrossTenantAreRejected() {
        biz.checkPreviewAccess(23, "latest");
        assertThrows(BuzzException.class, () -> biz.checkPreviewAccess(23, "history"));
        file.setFileId("replacement");
        assertThrows(BuzzException.class, () -> biz.checkPreviewAccess(23, "latest"));
        TenantContext.setTenantId("other");
        assertThrows(BuzzException.class, () -> biz.checkPreviewAccess(23, "replacement"));
    }
}

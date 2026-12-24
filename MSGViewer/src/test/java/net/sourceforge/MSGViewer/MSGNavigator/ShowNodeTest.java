package net.sourceforge.MSGViewer.MSGNavigator;

import at.redeye.FrameWork.base.Root;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.DocumentEntry;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import javax.swing.*;
import java.awt.*;
import java.io.ByteArrayInputStream;
import java.util.concurrent.atomic.AtomicReference;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assumptions.assumeFalse;

class ShowNodeTest {
    @BeforeAll
    static void disableWhenHeadless() {
        assumeFalse(GraphicsEnvironment.isHeadless());
    }

    @Test
    void should_render_guid_stream_with_guid_byte_order() throws Exception {
        String streamName = "__substg1.0_00020102";
        // [MS-OXMSG] 2.2.3.1.1; FlatUID byte order per [MS-OXCDATA] 2.5.1.
        byte[] bytes = {
                0x67, 0x45, 0x23, 0x01, (byte) 0xAB, (byte) 0x89, (byte) 0xEF, (byte) 0xCD,
                0x01, 0x23, 0x45, 0x67, (byte) 0x89, (byte) 0xAB, (byte) 0xCD, (byte) 0xEF
        };

        try (POIFSFileSystem fileSystem = new POIFSFileSystem()) {
            DirectoryNode directory = fileSystem.getRoot();
            DocumentEntry document = directory.createDocument(streamName, new ByteArrayInputStream(bytes));
            TreeNodeContainer container = new TreeNodeContainer(document, streamName, bytes);
            AtomicReference<String> renderedText = new AtomicReference<>();

            SwingUtilities.invokeAndWait(() -> {
                ShowNode dialog = new ShowNode(new Root("test app"), container);
                try {
                    JScrollPane scrollPane = (JScrollPane) dialog.getContentPane().getComponent(0);
                    renderedText.set(((JTextArea) scrollPane.getViewport().getView()).getText());
                } finally {
                    dialog.dispose();
                }
            });

            assertThat(renderedText.get())
                    .contains("INDEX:  3 {01234567-89ab-cdef-0123-456789abcdef}");
        }
    }
}
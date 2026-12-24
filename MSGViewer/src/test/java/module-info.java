module msgviewer {
    exports net.sourceforge.MSGViewer;
    exports net.sourceforge.MSGViewer.MSGNavigator;

    requires FrameWorkMinimized;
    requires msgparser;
    requires jericho.html;
    requires jakarta.mail;
    requires org.apache.commons.codec;
    requires org.apache.commons.io;
    requires org.apache.commons.lang3;
    requires org.apache.commons.validator;
    requires org.apache.logging.log4j;

    requires org.junit.jupiter.api;
    requires org.junit.jupiter.params;
    requires org.assertj.core;
    requires com.google.common.jimfs;
    requires org.mockito.junit.jupiter;

    opens net.sourceforge.MSGViewer to org.junit.platform.commons;
    opens net.sourceforge.MSGViewer.MSGNavigator to org.junit.platform.commons;
    opens net.sourceforge.MSGViewer.factory.mbox to org.junit.platform.commons;
    opens net.sourceforge.MSGViewer.factory.msg to org.junit.platform.commons;
    opens net.sourceforge.MSGViewer.factory.msg.lib to org.junit.platform.commons;
    opens net.sourceforge.MSGViewer.rtfparser to org.junit.platform.commons;
}

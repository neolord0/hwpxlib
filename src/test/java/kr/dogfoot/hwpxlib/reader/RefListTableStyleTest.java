package kr.dogfoot.hwpxlib.reader;

import kr.dogfoot.hwpxlib.object.HWPXFile;
import kr.dogfoot.hwpxlib.reader.common.ElementReaderManager;
import org.junit.Assert;
import org.junit.Test;

import java.io.FileInputStream;

public class RefListTableStyleTest {
    @Test
    public void readTableStyleElements() throws Exception {
        ElementReaderManager manager = new ElementReaderManager();
        HWPXFile hwpxFile = new HWPXFile();
        ContentFilesReader contentFilesReader = new ContentFilesReader(manager);
        contentFilesReader.read(hwpxFile, new FileInputStream("testFile/reader_writer/header_tableStyle.xml"), true);

        Assert.assertNotNull(hwpxFile.headerXMLFile().refList());
        Assert.assertNotNull(hwpxFile.headerXMLFile().refList().borderFills());
        Assert.assertEquals(1, hwpxFile.headerXMLFile().refList().borderFills().count());
    }
}

package opgit.scannerapp;

import opgit.scannerapp.service.ScannerService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ScannerServiceTest {

    @Autowired
    ScannerService scannerService;

    @Test
    void scan() {

        scannerService.scan();

    }
}
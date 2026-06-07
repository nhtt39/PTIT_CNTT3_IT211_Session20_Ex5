package btvn.it211_ss20_ex5.client;

import btvn.it211_ss20_ex5.dto.QrRequest;
import btvn.it211_ss20_ex5.dto.QrResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(
        name = "qr-generator-client",
        url = "${qr.api.url}"
)
public interface QrGeneratorClient {

    @PostMapping("/qr")
    QrResponse generateQr(QrRequest request);
}
package spring.architecture.outbound.restclient.feign;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "user-api", url = "${spring.api-solicita}")
public interface PaymentFeignClient {
}



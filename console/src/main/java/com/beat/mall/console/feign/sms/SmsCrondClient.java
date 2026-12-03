package com.beat.mall.console.feign.sms;

import com.beat.mall.common.entity.sms.SmsCrond;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "module", contextId = "smsCrondClient", path = "/feign/smsCrond")
public interface SmsCrondClient {
    @RequestMapping("/info")
    SmsCrond getById(@RequestParam("id") Long id);

    @RequestMapping("/detail")
    SmsCrond extractById(@RequestParam("id") Long id);

    @PutMapping("/update")
    Long update(@RequestBody SmsCrond entity);

    @RequestMapping("/create")
    Long insert(@RequestParam("phone") String phone);

    @RequestMapping("/delete")
    int delete(@RequestParam("id") Long id);

    @RequestMapping("/list")
    List<SmsCrond> getAll();

    @RequestMapping("/status")
    SmsCrond getByStatus(@RequestParam("status") int status);
}

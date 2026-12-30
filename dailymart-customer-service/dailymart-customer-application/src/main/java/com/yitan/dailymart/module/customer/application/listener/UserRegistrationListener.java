/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.application.listener;

import com.yitan.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.yitan.dailymart.module.customer.domain.model.event.UserRegisteredEvent;
import com.yitan.dailymart.module.customer.domain.repository.CustomerUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserRegistrationListener {

    private final CustomerUserRepository customerUserRepository;

    /**
     * 监听用户注册事件，并在当前事务正式提交之前执行该方法。
     * @param userRegisteredEvent
     */
    @TransactionalEventListener(phase = TransactionPhase.BEFORE_COMMIT)
    public void handlerUserRegisteredEvent(UserRegisteredEvent userRegisteredEvent) {
        CustomerUser customerUser = (CustomerUser) userRegisteredEvent.getSource();

        log.info("用户 {} 成功注册，触发增加积分操作", customerUser.getUserName().userName());

        customerUser.addPoints(+100, "注册用户赠送积分");
        customerUserRepository.save(customerUser);
    }
}

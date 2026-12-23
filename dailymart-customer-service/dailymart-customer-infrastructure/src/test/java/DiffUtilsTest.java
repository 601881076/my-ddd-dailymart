/*
 * DailyMart is a microservice-based e-commerce project implemented
 * with Domain-Driven Design (DDD).
 * Copyright (C) 2023 Java日知录
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

import com.dailymart.module.customer.domain.model.aggregate.CustomerUser;
import com.dailymart.module.customer.domain.model.valueobject.Points;
import com.dailymart.module.customer.domain.model.valueobject.UserId;
import com.yitan.dailymart.springboot.starter.ddd.diff.EntityDiff;
import com.yitan.dailymart.springboot.starter.ddd.util.DiffUtils;
import com.yitan.dailymart.springboot.starter.ddd.util.SnapshotUtils;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DiffUtilsTest {
    
    @Test
    public void diffObject() throws IllegalAccessException, IOException, ClassNotFoundException {
        // 实时对象
        CustomerUser realObj = CustomerUser.builder()
                .id(new UserId(31L))
                .points(new Points(100))
                .build();
        
        // 快照对象
        CustomerUser snapshotObj = SnapshotUtils.snapshot(realObj);
        snapshotObj.setId(new UserId(2L));
        snapshotObj.setPoints(new Points(200));
        
        EntityDiff diff = DiffUtils.diff(realObj, snapshotObj);
        
        assertTrue(diff.isSelfModified());
        assertEquals(2, diff.getDiffs().size());
        
        System.out.println("========非集合类型 Diff 校验通过========");
        
    }
    
    // @Test
    // public void diffWithList() throws IllegalAccessException, IOException, ClassNotFoundException {
    // // 实时对象
    // Order realObj = Order.builder()
    // .id(new OrderId(31L))
    // .customerId(100L)
    // .totalAmount(new BigDecimal(100))
    // .recipientInfo(new RecipientInfo("zhangsan", "安徽省合肥市", "123456"))
    // .build();
    //
    // List<OrderItem> orderItems = new ArrayList<>();
    // orderItems.add(new OrderItem(new ItemId(1L), new OrderId(31L), 3, "你好", "Jam", "ISBN1", new BigDecimal(50)));
    // orderItems.add(new OrderItem(new ItemId(2L), new OrderId(31L), 3, "你好", "Jam", "ISBN2", new BigDecimal(50)));
    // realObj.setOrderItems(orderItems);
    //
    // Order snapshotObj = SnapshotUtils.snapshot(realObj);
    //
    // System.out.println("快照的list数据:" + snapshotObj.getOrderItems());
    //
    // realObj.getOrderItems().get(0).setISBN("ISBN-ABC");
    // realObj.getOrderItems().add(
    // new OrderItem(new ItemId(3L), new OrderId(31L), 3, "你好", "Jam", "ISBN3", new BigDecimal(50)));
    // realObj.getOrderItems().add(
    // new OrderItem(new ItemId(4L), new OrderId(31L), 3, "你好", "Jam", "ISBN4", new BigDecimal(50)));
    //
    // realObj.getOrderItems().remove(1);
    //
    // System.out.println("修改后list数据:" + realObj.getOrderItems());
    //
    // EntityDiff diff = DiffUtils.diff(snapshotObj, realObj);
    //
    // Diff lineItemDiffs = diff.getDiff("orderItems");
    //
    // if (lineItemDiffs instanceof ListDiff diffList) {
    // for (Diff diff1 : diffList) {
    // System.out.println(diff1.getType());
    // System.out.println("oldValue:" + diff1.getOldValue());
    // System.out.println("newValue:" + diff1.getNewValue());
    // }
    // }
    //
    // assertTrue(diff.isSelfModified());
    // assertEquals(1, diff.getDiffs().size());
    //
    // System.out.println("========集合类型 Diff 校验通过========");
    // }
    
    // @Test
    // public void diffWithNormal() throws IllegalAccessException, IOException, ClassNotFoundException {
    // //实时对象
    // Order realObj = Order.builder()
    // .id(new OrderId(31L))
    // .customerId(100L)
    // .totalAmount(new BigDecimal(100))
    // .recipientInfo(new RecipientInfo("zhangsan","安徽省合肥市","123456"))
    // .build();
    //
    //
    // List<OrderInfo> orderInfos = new ArrayList<>();
    // orderInfos.add(new OrderInfo("1","111"));
    // orderInfos.add(new OrderInfo("2","222"));
    // realObj.setOrderInfos(orderInfos);
    //
    // Order snapshotObj = SnapshotUtils.snapshot(realObj);
    //
    // System.out.println("快照的list数据:" + snapshotObj.getOrderInfos());
    //
    // realObj.getOrderInfos().get(0).setISBN("ISBN-111");
    //
    // realObj.getOrderInfos().add(
    // new OrderInfo("3","333")
    // );
    //
    // realObj.getOrderInfos().remove(1);
    //
    // realObj.getOrderInfos().add(
    // new OrderInfo("4","444")
    // );
    //
    // System.out.println("修改后list数据:" + realObj.getOrderInfos());
    //
    // EntityDiff diff = DiffUtils.diff(snapshotObj, realObj);
    //
    // Diff orderInfoDiffs = diff.getDiff("orderInfos");
    // if (orderInfoDiffs instanceof ListDiff diffList) {
    // for (Diff diff1 : diffList) {
    // System.out.println(diff1.getType());
    // System.out.println("oldValue:"+diff1.getOldValue());
    // System.out.println("newValue:"+diff1.getNewValue());
    // }
    // }
    // }
    
}

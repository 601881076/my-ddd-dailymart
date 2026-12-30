/*
 * DailyMart
 */

package com.yitan.dailymart.module.customer.domain.model.valueobject;

import com.yitan.dailymart.springboot.starter.ddd.marker.Identifier;
import lombok.Data;

import java.io.Serial;
import java.util.Objects;

/**
 * Description 实体类主键
 * Author
 * Date 2026/6/12
 * Version 1.0
 **/
@Data
public class RecordId implements Identifier<Long> {

    @Serial
    private static final long serialVersionUID = 1L;

    private Long id;

    /**
     * 获取主键ID
     * @return  主键ID
     */
    @Override
    public Long getValue() {
        return id;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        RecordId recordId = (RecordId) o;
        return Objects.equals(id, recordId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return id.toString();
    }
}

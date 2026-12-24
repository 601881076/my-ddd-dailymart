/*
 * DailyMart
 */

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

package com.yitan.dailymart.springboot.starter.ddd.util;

import com.yitan.dailymart.springboot.starter.ddd.marker.Aggregate;

import java.io.*;

/**
 * 深度拷贝工具类 给聚合打快照
 */
public class SnapshotUtils {

    /**
     * Creates a deep copy of the given aggregate object.
     *
     * @param aggregate the aggregate object to be copied
     * @param <T>       the type of the aggregate object
     * @return the deep copied aggregate object
     * @throws IOException            if an I/O error occurs
     * @throws ClassNotFoundException if a class is not found during deserialization
     */
    @SuppressWarnings("unchecked")
    public static <T extends Aggregate<?> & Serializable> T snapshot(T aggregate) throws IOException, ClassNotFoundException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        ObjectOutputStream oos = new ObjectOutputStream(bos);
        oos.writeObject(aggregate);

        ByteArrayInputStream bis = new ByteArrayInputStream(bos.toByteArray());
        ObjectInputStream ois = new ObjectInputStream(bis);
        return (T) ois.readObject();
    }
}

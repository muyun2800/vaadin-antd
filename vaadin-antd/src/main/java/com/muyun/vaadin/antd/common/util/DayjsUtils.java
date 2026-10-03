package com.muyun.vaadin.antd.common.util;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;

/**
 * DayjsUtils 工具类， 兼容 dayjs， 兼容 antd datepicker
 * 前端使用了dayjs，它的toJson方法返回 utc 0时区时间，示例：2021-09-05T08:00:00.000Z。
 *
 * @author muyun
 **/
public class DayjsUtils {

    private DayjsUtils() {
        // nop
    }


    /**
     * 格式化日期成 UTC 时间, 示例 2025-04-22T09:05:06.000Z
     *
     * @param localDateTime
     * @return
     */
    public static String formatToUtc(LocalDateTime localDateTime) {
        // 先挂载到系统时区，再提取 Instant（即 UTC 时间戳）
        Instant instant = localDateTime.atZone(ZoneId.systemDefault()).toInstant();
        // instant格式化成 dayjs兼容的时间字符串
        return instant
                .truncatedTo(ChronoUnit.MILLIS)
                .atZone(ZoneOffset.UTC)
                // 示例： 2025-04-22T09:05:06.000Z
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSX"));

    }


    /**
     * @param localTimeList
     * @return
     */
    public static List<String> formatToUtcList(List<LocalTime> localTimeList) {
        if (localTimeList == null) {
            throw new IllegalArgumentException("localTimeList can not be null");
        }
        if (localTimeList.size() != 2) {
            throw new IllegalArgumentException("localTimeList size must be 2");
        }
        return localTimeList.stream().map(item -> {
            // 补齐日期部分
            LocalDateTime localDateTime = LocalDateTime.of(LocalDate.now(), item);
            return formatToUtc(localDateTime);
        }).toList();

    }


    /**
     * 解析 UTC 时间字符串
     *
     * @param dateUtc 示例： 2025-04-22T09:05:06.000Z
     * @return
     */
    public static LocalDateTime parseFromUtc(String dateUtc) {
        // 前端使用了dayjs，它的toJson方法返回 utc 0时区时间，示例：2021-09-05T08:00:00.000Z。
        // 这里需要转换成本地时间。
        Instant instant = Instant.parse(dateUtc);
        return LocalDateTime.ofInstant(instant, ZoneId.systemDefault());
    }


    /**
     * 解析 UTC 时间字符串
     *
     * @param dateUtcList
     * @return
     */
    public static List<LocalTime> parseFromUtcList(List<String> dateUtcList) {
        //
        return dateUtcList.stream()
                          .map(item -> {
                              LocalDateTime localDateTime = parseFromUtc(item);
                              return localDateTime.toLocalTime();
                          }).toList();
    }


}

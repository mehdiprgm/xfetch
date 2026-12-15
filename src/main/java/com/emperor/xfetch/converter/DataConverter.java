package com.emperor.xfetch.converter;


/**
 * Provides high‑level data size conversion utilities for translating values
 * between different {@code DataUnit} types.
 *
 * <p>
 * This class offers a static method that performs precise and consistent
 * conversions between any two supported digital storage units. It operates by
 * converting the input value to bytes using the source unit, and then
 * transforming the byte count into the target unit.
 * </p>
 *
 * <p>
 * The design of this class follows a simple utility‑based pattern, making the
 * conversion method stateless, thread‑safe, and efficient for repeated
 * operations. Since no internal state is maintained, the method is safe to use
 * concurrently across multiple threads.
 * </p>
 *
 * <p>
 * Example usage:
 * </p>
 *
 * <pre>
 * double gib = DataConverter.convert(10, DataUnit.GB, DataUnit.GIB);
 * </pre>
 *
 * <p>
 * This converts {@code 10 GB} (SI) into its IEC equivalent in {@code GiB}.
 * </p>
 *
 * <p>
 * Notes and considerations:
 * </p>
 * <ul>
 *     <li>The computation may lose fractional precision when converting from
 *     {@code double} to {@code long} during the byte calculation step.</li>
 *     <li>This method does not check for overflow when converting very large
 *     values multiplied by the byte factor.</li>
 *     <li>All conversions rely on the byte definitions stored in the provided
 *     {@code DataUnit} instances.</li>
 * </ul>
 *
 * <p>
 * This class is intended to serve as a simple, fast, and reliable conversion
 * helper for applications that work with digital storage values.
 * </p>
 *
 * @author Mehdi Lavasani (zenDEv2)
 * @version 2.0
 * @since 25
 */
public class DataConverter {

    /**
     * Converts a numerical value from one data unit to another.
     *
     * <p>
     * The conversion occurs in two stages:
     * </p>
     *
     * <ol>
     *     <li>The input value is converted to bytes using the source unit's
     *     byte size factor.</li>
     *     <li>The resulting byte count is converted into the target unit.</li>
     * </ol>
     *
     * <p>
     * This method supports both SI (decimal) and IEC (binary) units, allowing
     * arbitrary conversions such as:
     * </p>
     *
     * <ul>
     *     <li>MB → MiB</li>
     *     <li>GB → Bytes</li>
     *     <li>KiB → MB</li>
     * </ul>
     *
     * <p>
     * Example:
     * </p>
     *
     * <pre>
     * double result = DataConverter.convert(2.5, DataUnit.MB, DataUnit.KIB);
     * </pre>
     *
     * <p>
     * Precision notes:
     * </p>
     * <ul>
     *     <li>The intermediate byte calculation casts to {@code long}, so
     *     fractional values may truncate.</li>
     *     <li>The final return type is {@code double} to preserve fractional
     *     results after dividing bytes by the target unit size.</li>
     * </ul>
     *
     * @param value the numeric quantity expressed in the source unit
     * @param from  the source data unit to convert from
     * @param to    the target data unit to convert to
     * @return the converted result expressed in the target unit
     */
    public static double convert(double value, DataUnit from, DataUnit to) {
        long bytes = (long) (value * from.getBytes());
        return to.fromBytes(bytes);
    }

    /**
     * Converts a raw byte count into a human‑readable string representation using
     * binary size units. The method progressively scales the provided byte value
     * by factors of 1024 and assigns the appropriate unit suffix such as
     * bytes (B), kilobytes (KB), megabytes (MB), gigabytes (GB), or terabytes (TB).
     *
     * <p>
     * The resulting string is formatted using two decimal places in order to
     * provide a consistent and readable output suitable for user interface
     * presentation, file size displays, logging systems, or diagnostic messages.
     * This method is commonly useful in file management utilities, disk usage
     * analyzers, and graphical user interfaces where raw byte counts would be
     * difficult for users to interpret quickly.
     * </p>
     *
     * <p>
     * The conversion uses the conventional binary scaling model where:
     * </p>
     *
     * <ul>
     * <li>1 KB = 1024 bytes</li>
     * <li>1 MB = 1024 KB</li>
     * <li>1 GB = 1024 MB</li>
     * <li>1 TB = 1024 GB</li>
     * </ul>
     *
     * <p>
     * The method automatically selects the most appropriate unit such that the
     * numeric value remains below 1024 whenever possible. For example:
     * </p>
     *
     * <ul>
     * <li>512 → {@code 512.00 B}</li>
     * <li>2048 → {@code 2.00 KB}</li>
     * <li>1048576 → {@code 1.00 MB}</li>
     * </ul>
     *
     * <p>
     * If a negative value is supplied, the method does not attempt a conversion
     * and instead returns the literal string {@code "ERROR"} to indicate an
     * invalid input condition.
     * </p>
     *
     * <p>
     * This method performs no I/O operations and is safe to call repeatedly in
     * performance‑sensitive UI contexts such as table renderers or file listing
     * components.
     * </p>
     *
     * @param bytes
     * the raw size value expressed in bytes. This value may be fractional since
     * the parameter type is {@code double}, although typical usage involves
     * integer byte counts.
     *
     * @return
     * a formatted string containing the scaled size value with two decimal places
     * followed by the corresponding unit suffix. If the supplied value is negative,
     * the method returns the string {@code "ERROR"}.
     */
    public static String makeBytesReadable(double bytes) {
        if (bytes < 0) {
            return "ERROR";
        }

        String[] units = {"B", "KB", "MB", "GB", "TB"};
        int unitIndex = 0;

        while (bytes >= 1024 && unitIndex < units.length - 1) {
            bytes /= 1024;
            unitIndex++;
        }

        return String.format("%.2f %s", bytes, units[unitIndex]);
    }
}
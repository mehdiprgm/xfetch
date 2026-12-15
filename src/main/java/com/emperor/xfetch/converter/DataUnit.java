package com.emperor.xfetch.converter;

/**
 * Represents units used for measuring digital data sizes.
 *
 * <p>
 * This enumeration defines a set of common data storage units used in
 * computing systems. Each unit internally stores its size expressed in
 * bytes, allowing efficient and consistent conversion between units.
 * </p>
 *
 * <p>
 * The enumeration supports both major standards used for measuring
 * digital storage:
 * </p>
 *
 * <ul>
 *     <li><b>SI (Decimal) Units</b> — Based on powers of 1000.</li>
 *     <li><b>IEC (Binary) Units</b> — Based on powers of 1024.</li>
 * </ul>
 *
 * <p>
 * SI units are commonly used by storage manufacturers and networking
 * systems:
 * </p>
 *
 * <ul>
 *     <li>KB = 1,000 bytes</li>
 *     <li>MB = 1,000² bytes</li>
 *     <li>GB = 1,000³ bytes</li>
 * </ul>
 *
 * <p>
 * IEC units are used in operating systems, memory addressing, and
 * low‑level computing environments:
 * </p>
 *
 * <ul>
 *     <li>KiB = 1,024 bytes</li>
 *     <li>MiB = 1,024² bytes</li>
 *     <li>GiB = 1,024³ bytes</li>
 * </ul>
 *
 * <p>
 * Each constant stores a fixed conversion factor that represents the
 * number of bytes contained in one unit of that type. Conversion
 * operations are performed using this factor.
 * </p>
 *
 * <p>
 * Instances of this enumeration are immutable and thread‑safe.
 * </p>
 *
 * @author Mehdi Lavasani (zenDEv2)
 * @since 25
 * @version 1.0
 */
public enum DataUnit {
    BYTE(1),

    KB(1000),
    MB(1000L * 1000),
    GB(1000L * 1000 * 1000),

    KIB(1024),
    MIB(1024L * 1024),
    GIB(1024L * 1024 * 1024);

    private final long bytes;

    /**
     * Constructs a new {@code DataUnit} with the specified number of bytes.
     *
     * <p>
     * The provided value represents the number of bytes contained in a
     * single unit of the corresponding constant. This value is stored
     * internally and used by conversion methods to translate between
     * different units.
     * </p>
     *
     * <p>
     * The constructor is invoked automatically by the Java runtime when
     * the enum constants are initialized.
     * </p>
     *
     * @param bytes the number of bytes represented by one unit
     */
    DataUnit(long bytes) {
        this.bytes = bytes;
    }

    /**
     * Returns the number of bytes represented by a single unit of this
     * data unit.
     *
     * <p>
     * This value is the base conversion factor used internally for
     * translating between different storage units. For example:
     * </p>
     *
     * <ul>
     *     <li>{@code DataUnit.KB.getBytes()} returns {@code 1000}</li>
     *     <li>{@code DataUnit.KIB.getBytes()} returns {@code 1024}</li>
     * </ul>
     *
     * <p>
     * The returned value is constant for each enum instance and does
     * not change during the lifetime of the application.
     * </p>
     *
     * @return the number of bytes in one unit
     */
    public long getBytes() {
        return bytes;
    }

    /**
     * Converts a value expressed in this data unit into bytes.
     *
     * <p>
     * The conversion is performed by multiplying the supplied value by
     * the byte size associated with this unit.
     * </p>
     *
     * <p>
     * Example usage:
     * </p>
     *
     * <pre>
     * long bytes = DataUnit.MB.toBytes(5);
     * </pre>
     *
     * <p>
     * The above example converts {@code 5 MB} into its equivalent number
     * of bytes.
     * </p>
     *
     * <p>
     * Note that this method performs a direct multiplication and does not
     * check for numeric overflow. Extremely large values may exceed the
     * range of the {@code long} type.
     * </p>
     *
     * @param value the amount in this data unit
     * @return the equivalent number of bytes
     */
    public long toBytes(long value) {
        return value * bytes;
    }

    /**
     * Converts a number of bytes into the current data unit.
     *
     * <p>
     * The conversion is performed by dividing the specified byte count
     * by the byte size associated with this unit.
     * </p>
     *
     * <p>
     * The result is returned as a {@code double} in order to preserve
     * fractional values when the byte amount is not an exact multiple
     * of the unit size.
     * </p>
     *
     * <p>
     * Example usage:
     * </p>
     *
     * <pre>
     * double mb = DataUnit.MB.fromBytes(5000000);
     * </pre>
     *
     * <p>
     * This converts {@code 5,000,000} bytes into megabytes.
     * </p>
     *
     * @param bytes the number of bytes to convert
     * @return the equivalent value expressed in this data unit
     */
    public double fromBytes(long bytes) {
        return (double) bytes / this.bytes;
    }
}
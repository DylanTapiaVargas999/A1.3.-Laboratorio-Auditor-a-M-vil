package kotlin.time;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes2.dex */
public final class Duration implements Comparable {
    private static final long INFINITE;
    private static final long NEG_INFINITE;
    private final long rawValue;
    public static final Companion Companion = new Companion(null);
    private static final long ZERO = m544constructorimpl(0);

    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        long durationOfMillis;
        long durationOfMillis2;
        durationOfMillis = DurationKt.durationOfMillis(4611686018427387903L);
        INFINITE = durationOfMillis;
        durationOfMillis2 = DurationKt.durationOfMillis(-4611686018427387903L);
        NEG_INFINITE = durationOfMillis2;
    }

    private /* synthetic */ Duration(long j) {
        this.rawValue = j;
    }

    /* renamed from: appendFractional-impl  reason: not valid java name */
    private static final void m541appendFractionalimpl(long j, StringBuilder sb, int i, int i2, int i3, String str, boolean z) {
        String padStart;
        sb.append(i);
        if (i2 != 0) {
            sb.append('.');
            padStart = StringsKt__StringsKt.padStart(String.valueOf(i2), i3, '0');
            int i4 = -1;
            int length = padStart.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i5 = length - 1;
                    if (padStart.charAt(length) != '0') {
                        i4 = length;
                        break;
                    } else if (i5 < 0) {
                        break;
                    } else {
                        length = i5;
                    }
                }
            }
            int i6 = i4 + 1;
            if (z || i6 >= 3) {
                sb.append((CharSequence) padStart, 0, ((i4 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) padStart, 0, i6);
            }
            Intrinsics.checkNotNullExpressionValue(sb, "this.append(value, startIndex, endIndex)");
        }
        sb.append(str);
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ Duration m542boximpl(long j) {
        return new Duration(j);
    }

    /* renamed from: compareTo-LRDsOJo  reason: not valid java name */
    public static int m543compareToLRDsOJo(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.compare(j, j2);
        }
        int i = (((int) j) & 1) - (((int) j2) & 1);
        return m563isNegativeimpl(j) ? -i : i;
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m544constructorimpl(long j) {
        if (DurationJvmKt.getDurationAssertionsEnabled()) {
            if (m561isInNanosimpl(j)) {
                if (!new LongRange(-4611686018426999999L, 4611686018426999999L).contains(m557getValueimpl(j))) {
                    throw new AssertionError(m557getValueimpl(j) + " ns is out of nanoseconds range");
                }
            } else if (!new LongRange(-4611686018427387903L, 4611686018427387903L).contains(m557getValueimpl(j))) {
                throw new AssertionError(m557getValueimpl(j) + " ms is out of milliseconds range");
            } else if (new LongRange(-4611686018426L, 4611686018426L).contains(m557getValueimpl(j))) {
                throw new AssertionError(m557getValueimpl(j) + " ms is denormalized");
            }
        }
        return j;
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m545equalsimpl(long j, Object obj) {
        return (obj instanceof Duration) && j == ((Duration) obj).m569unboximpl();
    }

    /* renamed from: getAbsoluteValue-UwyO8pc  reason: not valid java name */
    public static final long m546getAbsoluteValueUwyO8pc(long j) {
        return m563isNegativeimpl(j) ? m567unaryMinusUwyO8pc(j) : j;
    }

    /* renamed from: getHoursComponent-impl  reason: not valid java name */
    public static final int m547getHoursComponentimpl(long j) {
        if (m562isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m549getInWholeHoursimpl(j) % 24);
    }

    /* renamed from: getInWholeDays-impl  reason: not valid java name */
    public static final long m548getInWholeDaysimpl(long j) {
        return m565toLongimpl(j, DurationUnit.DAYS);
    }

    /* renamed from: getInWholeHours-impl  reason: not valid java name */
    public static final long m549getInWholeHoursimpl(long j) {
        return m565toLongimpl(j, DurationUnit.HOURS);
    }

    /* renamed from: getInWholeMilliseconds-impl  reason: not valid java name */
    public static final long m550getInWholeMillisecondsimpl(long j) {
        return (m560isInMillisimpl(j) && m559isFiniteimpl(j)) ? m557getValueimpl(j) : m565toLongimpl(j, DurationUnit.MILLISECONDS);
    }

    /* renamed from: getInWholeMinutes-impl  reason: not valid java name */
    public static final long m551getInWholeMinutesimpl(long j) {
        return m565toLongimpl(j, DurationUnit.MINUTES);
    }

    /* renamed from: getInWholeSeconds-impl  reason: not valid java name */
    public static final long m552getInWholeSecondsimpl(long j) {
        return m565toLongimpl(j, DurationUnit.SECONDS);
    }

    /* renamed from: getMinutesComponent-impl  reason: not valid java name */
    public static final int m553getMinutesComponentimpl(long j) {
        if (m562isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m551getInWholeMinutesimpl(j) % 60);
    }

    /* renamed from: getNanosecondsComponent-impl  reason: not valid java name */
    public static final int m554getNanosecondsComponentimpl(long j) {
        if (m562isInfiniteimpl(j)) {
            return 0;
        }
        boolean m560isInMillisimpl = m560isInMillisimpl(j);
        long m557getValueimpl = m557getValueimpl(j);
        return (int) (m560isInMillisimpl ? DurationKt.millisToNanos(m557getValueimpl % 1000) : m557getValueimpl % 1000000000);
    }

    /* renamed from: getSecondsComponent-impl  reason: not valid java name */
    public static final int m555getSecondsComponentimpl(long j) {
        if (m562isInfiniteimpl(j)) {
            return 0;
        }
        return (int) (m552getInWholeSecondsimpl(j) % 60);
    }

    /* renamed from: getStorageUnit-impl  reason: not valid java name */
    private static final DurationUnit m556getStorageUnitimpl(long j) {
        return m561isInNanosimpl(j) ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
    }

    /* renamed from: getValue-impl  reason: not valid java name */
    private static final long m557getValueimpl(long j) {
        return j >> 1;
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m558hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    /* renamed from: isFinite-impl  reason: not valid java name */
    public static final boolean m559isFiniteimpl(long j) {
        return !m562isInfiniteimpl(j);
    }

    /* renamed from: isInMillis-impl  reason: not valid java name */
    private static final boolean m560isInMillisimpl(long j) {
        return (((int) j) & 1) == 1;
    }

    /* renamed from: isInNanos-impl  reason: not valid java name */
    private static final boolean m561isInNanosimpl(long j) {
        return (((int) j) & 1) == 0;
    }

    /* renamed from: isInfinite-impl  reason: not valid java name */
    public static final boolean m562isInfiniteimpl(long j) {
        return j == INFINITE || j == NEG_INFINITE;
    }

    /* renamed from: isNegative-impl  reason: not valid java name */
    public static final boolean m563isNegativeimpl(long j) {
        return j < 0;
    }

    /* renamed from: isPositive-impl  reason: not valid java name */
    public static final boolean m564isPositiveimpl(long j) {
        return j > 0;
    }

    /* renamed from: toLong-impl  reason: not valid java name */
    public static final long m565toLongimpl(long j, DurationUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        if (j == INFINITE) {
            return Long.MAX_VALUE;
        }
        if (j == NEG_INFINITE) {
            return Long.MIN_VALUE;
        }
        return DurationUnitKt__DurationUnitJvmKt.convertDurationUnit(m557getValueimpl(j), m556getStorageUnitimpl(j), unit);
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static String m566toStringimpl(long j) {
        int i;
        long j2;
        StringBuilder sb;
        int i2;
        int i3;
        String str;
        boolean z;
        if (j == 0) {
            return "0s";
        }
        if (j == INFINITE) {
            return "Infinity";
        }
        if (j == NEG_INFINITE) {
            return "-Infinity";
        }
        boolean m563isNegativeimpl = m563isNegativeimpl(j);
        StringBuilder sb2 = new StringBuilder();
        if (m563isNegativeimpl) {
            sb2.append('-');
        }
        long m546getAbsoluteValueUwyO8pc = m546getAbsoluteValueUwyO8pc(j);
        long m548getInWholeDaysimpl = m548getInWholeDaysimpl(m546getAbsoluteValueUwyO8pc);
        int m547getHoursComponentimpl = m547getHoursComponentimpl(m546getAbsoluteValueUwyO8pc);
        int m553getMinutesComponentimpl = m553getMinutesComponentimpl(m546getAbsoluteValueUwyO8pc);
        int m555getSecondsComponentimpl = m555getSecondsComponentimpl(m546getAbsoluteValueUwyO8pc);
        int m554getNanosecondsComponentimpl = m554getNanosecondsComponentimpl(m546getAbsoluteValueUwyO8pc);
        int i4 = 0;
        boolean z2 = m548getInWholeDaysimpl != 0;
        boolean z3 = m547getHoursComponentimpl != 0;
        boolean z4 = m553getMinutesComponentimpl != 0;
        boolean z5 = (m555getSecondsComponentimpl == 0 && m554getNanosecondsComponentimpl == 0) ? false : true;
        if (z2) {
            sb2.append(m548getInWholeDaysimpl);
            sb2.append('d');
            i4 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i5 = i4 + 1;
            if (i4 > 0) {
                sb2.append(' ');
            }
            sb2.append(m547getHoursComponentimpl);
            sb2.append('h');
            i4 = i5;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i6 = i4 + 1;
            if (i4 > 0) {
                sb2.append(' ');
            }
            sb2.append(m553getMinutesComponentimpl);
            sb2.append('m');
            i4 = i6;
        }
        if (z5) {
            int i7 = i4 + 1;
            if (i4 > 0) {
                sb2.append(' ');
            }
            if (m555getSecondsComponentimpl != 0 || z2 || z3 || z4) {
                i = 9;
                j2 = j;
                sb = sb2;
                i2 = m555getSecondsComponentimpl;
                i3 = m554getNanosecondsComponentimpl;
                str = "s";
                z = false;
            } else {
                if (m554getNanosecondsComponentimpl >= 1000000) {
                    i2 = m554getNanosecondsComponentimpl / 1000000;
                    i3 = m554getNanosecondsComponentimpl % 1000000;
                    str = "ms";
                    z = false;
                    i = 6;
                } else if (m554getNanosecondsComponentimpl >= 1000) {
                    i2 = m554getNanosecondsComponentimpl / 1000;
                    i3 = m554getNanosecondsComponentimpl % 1000;
                    str = "us";
                    z = false;
                    i = 3;
                } else {
                    sb2.append(m554getNanosecondsComponentimpl);
                    sb2.append("ns");
                    i4 = i7;
                }
                j2 = j;
                sb = sb2;
            }
            m541appendFractionalimpl(j2, sb, i2, i3, i, str, z);
            i4 = i7;
        }
        if (m563isNegativeimpl && i4 > 1) {
            sb2.insert(1, '(').append(')');
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }

    /* renamed from: unaryMinus-UwyO8pc  reason: not valid java name */
    public static final long m567unaryMinusUwyO8pc(long j) {
        long durationOf;
        durationOf = DurationKt.durationOf(-m557getValueimpl(j), ((int) j) & 1);
        return durationOf;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return m568compareToLRDsOJo(((Duration) obj).m569unboximpl());
    }

    /* renamed from: compareTo-LRDsOJo  reason: not valid java name */
    public int m568compareToLRDsOJo(long j) {
        return m543compareToLRDsOJo(this.rawValue, j);
    }

    public boolean equals(Object obj) {
        return m545equalsimpl(this.rawValue, obj);
    }

    public int hashCode() {
        return m558hashCodeimpl(this.rawValue);
    }

    public String toString() {
        return m566toStringimpl(this.rawValue);
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m569unboximpl() {
        return this.rawValue;
    }
}

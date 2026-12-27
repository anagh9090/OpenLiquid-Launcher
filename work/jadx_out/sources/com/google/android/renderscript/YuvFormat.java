package com.google.android.renderscript;

import B4.a;
import e2.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class YuvFormat {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ YuvFormat[] $VALUES;
    public static final YuvFormat NV21 = new YuvFormat("NV21", 0, 17);
    public static final YuvFormat YV12 = new YuvFormat("YV12", 1, 842094169);
    private final int value;

    private static final /* synthetic */ YuvFormat[] $values() {
        return new YuvFormat[]{NV21, YV12};
    }

    static {
        YuvFormat[] $values = $values();
        $VALUES = $values;
        $ENTRIES = e.p($values);
    }

    private YuvFormat(String str, int i6, int i7) {
        this.value = i7;
    }

    public static a getEntries() {
        return $ENTRIES;
    }

    public static YuvFormat valueOf(String str) {
        return (YuvFormat) Enum.valueOf(YuvFormat.class, str);
    }

    public static YuvFormat[] values() {
        return (YuvFormat[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}

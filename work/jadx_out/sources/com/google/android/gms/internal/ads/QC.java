package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class QC {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && QC.class == obj.getClass()) {
            if (Float.compare(0.0f, 0.0f) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(0.0f) + 16337;
    }
}

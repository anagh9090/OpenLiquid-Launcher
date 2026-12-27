package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import java.util.Objects;

/* loaded from: classes.dex */
public final class OD {

    /* renamed from: a, reason: collision with root package name */
    public final String f9574a;

    /* renamed from: b, reason: collision with root package name */
    public final ND f9575b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f9576c;

    static {
        if (AbstractC1230sp.f14158a < 31) {
            new OD("");
        } else {
            int i6 = ND.f9449b;
        }
    }

    public OD(LogSessionId logSessionId, String str) {
        this.f9575b = new ND(logSessionId);
        this.f9574a = str;
        this.f9576c = new Object();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OD)) {
            return false;
        }
        OD od = (OD) obj;
        if (Objects.equals(this.f9574a, od.f9574a) && Objects.equals(this.f9575b, od.f9575b) && Objects.equals(this.f9576c, od.f9576c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f9574a, this.f9575b, this.f9576c);
    }

    public OD(String str) {
        K.W(AbstractC1230sp.f14158a < 31);
        this.f9574a = str;
        this.f9575b = null;
        this.f9576c = new Object();
    }
}

package com.google.android.gms.internal.ads;

/* loaded from: classes.dex */
public final class WF {

    /* renamed from: a, reason: collision with root package name */
    public final long f10783a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10784b;

    public WF(long j6, long j7) {
        this.f10783a = j6;
        this.f10784b = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WF)) {
            return false;
        }
        WF wf = (WF) obj;
        if (this.f10783a == wf.f10783a && this.f10784b == wf.f10784b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f10783a) * 31) + ((int) this.f10784b);
    }
}

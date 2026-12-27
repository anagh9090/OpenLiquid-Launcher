package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class Ig {
    public static final Ig e = new Ig(-1, -1, -1);

    /* renamed from: a, reason: collision with root package name */
    public final int f8738a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8739b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8740c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8741d;

    public Ig(int i6, int i7, int i8) {
        int i9;
        this.f8738a = i6;
        this.f8739b = i7;
        this.f8740c = i8;
        if (AbstractC1230sp.d(i8)) {
            i9 = AbstractC1230sp.s(i8, i7);
        } else {
            i9 = -1;
        }
        this.f8741d = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ig)) {
            return false;
        }
        Ig ig = (Ig) obj;
        if (this.f8738a == ig.f8738a && this.f8739b == ig.f8739b && this.f8740c == ig.f8740c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f8738a), Integer.valueOf(this.f8739b), Integer.valueOf(this.f8740c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat[sampleRate=");
        sb.append(this.f8738a);
        sb.append(", channelCount=");
        sb.append(this.f8739b);
        sb.append(", encoding=");
        return Up.p(sb, this.f8740c, "]");
    }
}

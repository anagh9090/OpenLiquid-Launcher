package com.google.android.gms.internal.ads;

/* renamed from: com.google.android.gms.internal.ads.eE, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0599eE extends Exception {

    /* renamed from: k, reason: collision with root package name */
    public final int f12000k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f12001l;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0599eE(int i6, int i7, int i8, int i9, A0 a02, boolean z5, RuntimeException runtimeException) {
        super(r5.toString(), runtimeException);
        String str;
        String valueOf = String.valueOf(a02);
        StringBuilder r5 = Up.r("AudioTrack init failed ", i6, " Config(", i7, ", ");
        r5.append(i8);
        r5.append(", ");
        r5.append(i9);
        r5.append(") ");
        r5.append(valueOf);
        if (true != z5) {
            str = "";
        } else {
            str = " (recoverable)";
        }
        r5.append(str);
        this.f12000k = i6;
        this.f12001l = z5;
    }
}

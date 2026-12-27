package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: classes.dex */
public class TA extends IOException {

    /* renamed from: k, reason: collision with root package name */
    public boolean f10291k;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, com.google.android.gms.internal.ads.SA] */
    public static SA a() {
        return new IOException("Protocol message tag had invalid wire type.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, com.google.android.gms.internal.ads.TA] */
    public static TA b() {
        return new IOException("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, com.google.android.gms.internal.ads.TA] */
    public static TA c() {
        return new IOException("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, com.google.android.gms.internal.ads.TA] */
    public static TA d() {
        return new IOException("Failed to parse the message.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.io.IOException, com.google.android.gms.internal.ads.TA] */
    public static TA e() {
        return new IOException("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}

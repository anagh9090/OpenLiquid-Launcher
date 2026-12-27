package b1;

import java.security.MessageDigest;
import t1.C2126e;
import t1.InterfaceC2124c;

/* renamed from: b1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0220g implements InterfaceC2124c {

    /* renamed from: k, reason: collision with root package name */
    public final MessageDigest f6687k;

    /* renamed from: l, reason: collision with root package name */
    public final C2126e f6688l = new Object();

    /* JADX WARN: Type inference failed for: r0v0, types: [t1.e, java.lang.Object] */
    public C0220g(MessageDigest messageDigest) {
        this.f6687k = messageDigest;
    }

    @Override // t1.InterfaceC2124c
    public final C2126e b() {
        return this.f6688l;
    }
}

package com.google.android.gms.internal.ads;

import android.provider.Settings;
import android.util.Base64;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import y1.C2249a;
import y1.C2250b;

/* renamed from: com.google.android.gms.internal.ads.h5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0722h5 extends AbstractCallableC1159r5 {

    /* renamed from: s, reason: collision with root package name */
    public static volatile Long f12334s;

    /* renamed from: u, reason: collision with root package name */
    public static volatile Long f12336u;

    /* renamed from: w, reason: collision with root package name */
    public static volatile String f12338w;

    /* renamed from: y, reason: collision with root package name */
    public static volatile Long f12340y;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f12342r;

    /* renamed from: t, reason: collision with root package name */
    public static final Object f12335t = new Object();

    /* renamed from: v, reason: collision with root package name */
    public static final Object f12337v = new Object();

    /* renamed from: x, reason: collision with root package name */
    public static final Object f12339x = new Object();

    /* renamed from: z, reason: collision with root package name */
    public static final Object f12341z = new Object();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0722h5(X4 x42, String str, String str2, C0677g4 c0677g4, int i6, int i7, int i8) {
        super(x42, str, str2, c0677g4, i6, i7);
        this.f12342r = i8;
    }

    private final void c() {
        String str = (String) this.f13927o.invoke(null, null);
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            c0677g4.e();
            C1115q4.c0((C1115q4) c0677g4.f8546l, str);
        }
    }

    private final void d() {
        C0677g4 c0677g4 = this.f13926n;
        c0677g4.e();
        C1115q4.z0((C1115q4) c0677g4.f8546l, -1L);
        C0677g4 c0677g42 = this.f13926n;
        c0677g42.e();
        C1115q4.A0((C1115q4) c0677g42.f8546l, -1L);
        int[] iArr = (int[]) this.f13927o.invoke(null, this.f13923k.f10899a);
        synchronized (this.f13926n) {
            try {
                C0677g4 c0677g43 = this.f13926n;
                long j6 = iArr[0];
                c0677g43.e();
                C1115q4.z0((C1115q4) c0677g43.f8546l, j6);
                C0677g4 c0677g44 = this.f13926n;
                long j7 = iArr[1];
                c0677g44.e();
                C1115q4.A0((C1115q4) c0677g44.f8546l, j7);
                int i6 = iArr[2];
                if (i6 != Integer.MIN_VALUE) {
                    C0677g4 c0677g45 = this.f13926n;
                    c0677g45.e();
                    C1115q4.R((C1115q4) c0677g45.f8546l, i6);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void e() {
        if (f12334s == null) {
            synchronized (f12335t) {
                try {
                    if (f12334s == null) {
                        f12334s = (Long) this.f13927o.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            long longValue = f12334s.longValue();
            c0677g4.e();
            C1115q4.G((C1115q4) c0677g4.f8546l, longValue);
        }
    }

    private final void f() {
        if (!this.f13923k.f10909m) {
            synchronized (this.f13926n) {
                C0677g4 c0677g4 = this.f13926n;
                String str = (String) this.f13927o.invoke(null, this.f13923k.f10899a);
                c0677g4.e();
                C1115q4.d0((C1115q4) c0677g4.f8546l, str);
            }
            return;
        }
        l();
    }

    private final void g() {
        if (f12336u == null) {
            synchronized (f12337v) {
                try {
                    if (f12336u == null) {
                        f12336u = (Long) this.f13927o.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            long longValue = f12336u.longValue();
            c0677g4.e();
            C1115q4.I0((C1115q4) c0677g4.f8546l, longValue);
        }
    }

    private final void h() {
        C0677g4 c0677g4 = this.f13926n;
        c0677g4.e();
        C1115q4.w0((C1115q4) c0677g4.f8546l, "E");
        if (f12338w == null) {
            synchronized (f12339x) {
                try {
                    if (f12338w == null) {
                        f12338w = (String) this.f13927o.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        synchronized (this.f13926n) {
            C0677g4 c0677g42 = this.f13926n;
            String str = f12338w;
            c0677g42.e();
            C1115q4.w0((C1115q4) c0677g42.f8546l, str);
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [com.google.android.gms.internal.ads.L, com.google.android.gms.internal.ads.Q4] */
    private final void i() {
        Boolean bool = (Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14678u2);
        bool.getClass();
        String str = (String) this.f13927o.invoke(null, this.f13923k.f10899a, bool);
        ?? l2 = new L();
        l2.f9823c = -1L;
        l2.f9824d = -1L;
        HashMap m5 = L.m(str);
        if (m5 != null) {
            l2.f9823c = ((Long) m5.get(0)).longValue();
            l2.f9824d = ((Long) m5.get(1)).longValue();
        }
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            long j6 = l2.f9823c;
            c0677g4.e();
            C1115q4.y0((C1115q4) c0677g4.f8546l, j6);
            C0677g4 c0677g42 = this.f13926n;
            long j7 = l2.f9824d;
            c0677g42.e();
            C1115q4.S((C1115q4) c0677g42.f8546l, j7);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.google.android.gms.internal.ads.L, com.google.android.gms.internal.ads.U4] */
    private final void j() {
        synchronized (this.f13926n) {
            String str = (String) this.f13927o.invoke(null, null);
            ?? l2 = new L();
            HashMap m5 = L.m(str);
            if (m5 != null) {
                l2.f10378c = (Long) m5.get(0);
                l2.f10379d = (Long) m5.get(1);
            }
            C0677g4 c0677g4 = this.f13926n;
            long longValue = l2.f10378c.longValue();
            c0677g4.e();
            C1115q4.K((C1115q4) c0677g4.f8546l, longValue);
            C0677g4 c0677g42 = this.f13926n;
            long longValue2 = l2.f10379d.longValue();
            c0677g42.e();
            C1115q4.L((C1115q4) c0677g42.f8546l, longValue2);
        }
    }

    private final void k() {
        if (f12340y == null) {
            synchronized (f12341z) {
                try {
                    if (f12340y == null) {
                        f12340y = (Long) this.f13927o.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        synchronized (this.f13926n) {
            C0677g4 c0677g4 = this.f13926n;
            long longValue = f12340y.longValue();
            c0677g4.e();
            C1115q4.x((C1115q4) c0677g4.f8546l, longValue);
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public final void a() {
        int i6 = 2;
        switch (this.f12342r) {
            case 0:
                e();
                return;
            case 1:
                g();
                return;
            case 2:
                h();
                return;
            case 3:
                k();
                return;
            case 4:
                c();
                return;
            case 5:
                C0677g4 c0677g4 = this.f13926n;
                c0677g4.e();
                C1115q4.l0((C1115q4) c0677g4.f8546l, 3);
                try {
                    if (true != ((Boolean) this.f13927o.invoke(null, this.f13923k.f10899a)).booleanValue()) {
                        i6 = 1;
                    }
                    c0677g4.e();
                    C1115q4.l0((C1115q4) c0677g4.f8546l, i6);
                    return;
                } catch (InvocationTargetException e) {
                    if (e.getTargetException() instanceof Settings.SettingNotFoundException) {
                        return;
                    } else {
                        throw e;
                    }
                }
            case 6:
                d();
                return;
            case 7:
                f();
                return;
            case 8:
                if (true != ((Boolean) this.f13927o.invoke(null, this.f13923k.f10899a)).booleanValue()) {
                    i6 = 1;
                }
                C0677g4 c0677g42 = this.f13926n;
                c0677g42.e();
                C1115q4.o0((C1115q4) c0677g42.f8546l, i6);
                return;
            case 9:
                C0677g4 c0677g43 = this.f13926n;
                c0677g43.e();
                C1115q4.C0((C1115q4) c0677g43.f8546l, -1L);
                long longValue = ((Long) this.f13927o.invoke(null, this.f13923k.f10899a)).longValue();
                c0677g43.e();
                C1115q4.C0((C1115q4) c0677g43.f8546l, longValue);
                return;
            case 10:
                i();
                return;
            case 11:
                C0677g4 c0677g44 = this.f13926n;
                try {
                    if (true != ((Boolean) this.f13927o.invoke(null, this.f13923k.f10899a)).booleanValue()) {
                        i6 = 1;
                    }
                    c0677g44.e();
                    C1115q4.n0((C1115q4) c0677g44.f8546l, i6);
                    return;
                } catch (InvocationTargetException unused) {
                    c0677g44.e();
                    C1115q4.n0((C1115q4) c0677g44.f8546l, 3);
                    return;
                }
            case 12:
                j();
                return;
            default:
                C0677g4 c0677g45 = this.f13926n;
                c0677g45.e();
                C1115q4.k0((C1115q4) c0677g45.f8546l, 3);
                boolean booleanValue = ((Boolean) this.f13927o.invoke(null, this.f13923k.f10899a)).booleanValue();
                synchronized (this.f13926n) {
                    try {
                        if (booleanValue) {
                            C0677g4 c0677g46 = this.f13926n;
                            c0677g46.e();
                            C1115q4.k0((C1115q4) c0677g46.f8546l, 2);
                        } else {
                            C0677g4 c0677g47 = this.f13926n;
                            c0677g47.e();
                            C1115q4.k0((C1115q4) c0677g47.f8546l, 1);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5
    public void b() {
        switch (this.f12342r) {
            case 7:
                X4 x42 = this.f13923k;
                if (x42.f10912p) {
                    super.b();
                    return;
                } else {
                    if (x42.f10909m) {
                        l();
                        return;
                    }
                    return;
                }
            default:
                super.b();
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.AbstractCallableC1159r5, java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        switch (this.f12342r) {
            case 7:
                b();
                return null;
            default:
                return super.call();
        }
    }

    public void l() {
        Future future;
        X4 x42 = this.f13923k;
        C2250b c2250b = null;
        if (x42.g) {
            if (x42.f10903f == null && (future = x42.f10904h) != null) {
                try {
                    future.get(2000L, TimeUnit.MILLISECONDS);
                    x42.f10904h = null;
                } catch (InterruptedException | ExecutionException unused) {
                } catch (TimeoutException unused2) {
                    x42.f10904h.cancel(true);
                }
            }
            c2250b = x42.f10903f;
        }
        if (c2250b != null) {
            try {
                C2249a f6 = c2250b.f();
                String str = f6.f25115a;
                char[] cArr = Z4.f11109a;
                if (str != null && str.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
                    UUID fromString = UUID.fromString(str);
                    byte[] bArr = new byte[16];
                    ByteBuffer wrap = ByteBuffer.wrap(bArr);
                    wrap.putLong(fromString.getMostSignificantBits());
                    wrap.putLong(fromString.getLeastSignificantBits());
                    str = Base64.encodeToString(bArr, 11);
                }
                if (str != null) {
                    synchronized (this.f13926n) {
                        C0677g4 c0677g4 = this.f13926n;
                        c0677g4.e();
                        C1115q4.d0((C1115q4) c0677g4.f8546l, str);
                        C0677g4 c0677g42 = this.f13926n;
                        boolean z5 = f6.f25116b;
                        c0677g42.e();
                        C1115q4.e0((C1115q4) c0677g42.f8546l, z5);
                        C0677g4 c0677g43 = this.f13926n;
                        c0677g43.e();
                        C1115q4.q0((C1115q4) c0677g43.f8546l);
                    }
                }
            } catch (IOException unused3) {
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0722h5(X4 x42, C0677g4 c0677g4, int i6, int i7) {
        super(x42, "KvkOAolI09ZSAixqGUOtipMDBdKXVlslzVnQOpfDZOEJW+xbFKrK173Gu3h1RVkI", "SkMlFTLt8H3eQLYvgf87g2pXBfp4xPpxL3RMs974XSU=", c0677g4, i6, 44);
        this.f12342r = i7;
        switch (i7) {
            case 1:
                super(x42, "tnRfJM39LV6MDlXml8e8fAfi5JhKcsRyFSmagsP97rbE/0XgA5fRVLlLbAYUcu57", "TvLSh+Eka5RyCXMK4IvAvP4vfksx/KqJwxjzSKu7qQs=", c0677g4, i6, 22);
                return;
            case 2:
                super(x42, "+pOuZc4XP/KXmz3ZcR0Th/zrptiqFMKeADXdr6ffDtBODTAlpCvFIUU/DK0sXoAh", "l4qa5EABhdRHJHltXD4U8dy0wNZl4oyoZ9TbFONnMI4=", c0677g4, i6, 1);
                return;
            case 3:
            case 7:
            case 8:
            case 11:
            default:
                return;
            case 4:
                super(x42, "g3h/WBQ8k1SqFyNwcX6aXlyabMyZPKS0QgL4qcVfix1XI+70++CdiHkDZKRlUPQw", "8DR7pqgII7Dvg/rx7G/5VQ7MbFexA62WxQA5oVjQDIU=", c0677g4, i6, 89);
                return;
            case 5:
                super(x42, "d7YRusR2mxxBt1bBYjK2gXVvJl/MfqFw2IiZZVeFOFqksQBErGXLOKgf56kYtWpK", "q4VBjxb/Ij/RcUKEcmQK+TpC64QFNLpq6sfIawaWN1g=", c0677g4, i6, 49);
                return;
            case 6:
                super(x42, "2/TrxXzdli4Us4FPDPyGZmc5MrxtH8QgmFF/OAjS44SLVVLbzYRftaNDX3sVzVmu", "9ObkV+9nuY0gPBNLH25GoxM7YATuF1pi7IORvVFb3+Q=", c0677g4, i6, 5);
                return;
            case 9:
                super(x42, "I0TLK4/NNf4PWI9wQGA/sSwUTUIPgbxkHrNqtFLC41yDeZSimeJq/+llE4fAA31b", "eUrWQVF8FAlcOLX3Auj55rxdEWjF+0P5JAPLCHVKKQw=", c0677g4, i6, 12);
                return;
            case 10:
                super(x42, "WfvM4SeNDVyFarUKUVpVTE2MRQkjnaN4GpgwC5lMrmyQkCennlTSSkgCAZvzOVXK", "Kq6mcF8LH4HqXGyg5/DR3VvLtDExNTPXoCRIPhkdOGM=", c0677g4, i6, 3);
                return;
            case 12:
                super(x42, "6JHAw9/xzu8LcH4q9f7Udi9sTntehS9dfukXhX8DEHhp54WYBhd6ZhWkqnOAMGmY", "bFK3lRg0oaTUwYDrSsMiLa/j4LG9nRlI5KKEyt63x08=", c0677g4, i6, 51);
                return;
            case 13:
                super(x42, "5HcA415u1KU8m2yVlDZBhQQK+0IFNRmmWPxuAq0DnfPzSdJ/uWlnYMD1kKfkH6cZ", "u7Ufq5yuXkEXg69T8jpWuOOX55Q9g2DSVI1gtbNUvY8=", c0677g4, i6, 48);
                return;
        }
    }
}

package k1;

import X0.i;
import X0.k;
import a1.C0156f;
import a1.InterfaceC0151a;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import b1.C0216c;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: k1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1856a implements k {

    /* renamed from: f, reason: collision with root package name */
    public static final com.bumptech.glide.manager.d f21957f = new com.bumptech.glide.manager.d(16);
    public static final C0216c g = new C0216c(1);

    /* renamed from: a, reason: collision with root package name */
    public final Context f21958a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f21959b;

    /* renamed from: c, reason: collision with root package name */
    public final C0216c f21960c;

    /* renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.manager.d f21961d;
    public final g2.g e;

    public C1856a(Context context, ArrayList arrayList, InterfaceC0151a interfaceC0151a, C0156f c0156f) {
        com.bumptech.glide.manager.d dVar = f21957f;
        this.f21958a = context.getApplicationContext();
        this.f21959b = arrayList;
        this.f21961d = dVar;
        this.e = new g2.g(24, interfaceC0151a, c0156f);
        this.f21960c = g;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:30:0x0059
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1166)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:1022)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:55)
        */
    @Override // X0.k
    public final Z0.z a(java.lang.Object r8, int r9, int r10, X0.i r11) {
        /*
            r7 = this;
            r2 = r8
            java.nio.ByteBuffer r2 = (java.nio.ByteBuffer) r2
            b1.c r8 = r7.f21960c
            monitor-enter(r8)
            java.util.ArrayDeque r0 = r8.f6676a     // Catch: java.lang.Throwable -> L54
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L54
            W0.c r0 = (W0.c) r0     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L15
            W0.c r0 = new W0.c     // Catch: java.lang.Throwable -> L17
            r0.<init>()     // Catch: java.lang.Throwable -> L17
        L15:
            r5 = r0
            goto L1b
        L17:
            r0 = move-exception
            r9 = r0
            r1 = r7
            goto L57
        L1b:
            r0 = 0
            r5.f3794b = r0     // Catch: java.lang.Throwable -> L54
            byte[] r0 = r5.f3793a     // Catch: java.lang.Throwable -> L54
            r1 = 0
            java.util.Arrays.fill(r0, r1)     // Catch: java.lang.Throwable -> L54
            W0.b r0 = new W0.b     // Catch: java.lang.Throwable -> L54
            r0.<init>()     // Catch: java.lang.Throwable -> L54
            r5.f3795c = r0     // Catch: java.lang.Throwable -> L54
            r5.f3796d = r1     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r0 = r2.asReadOnlyBuffer()     // Catch: java.lang.Throwable -> L54
            r5.f3794b = r0     // Catch: java.lang.Throwable -> L54
            r0.position(r1)     // Catch: java.lang.Throwable -> L54
            java.nio.ByteBuffer r0 = r5.f3794b     // Catch: java.lang.Throwable -> L54
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Throwable -> L54
            r0.order(r1)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)
            r1 = r7
            r3 = r9
            r4 = r10
            r6 = r11
            i1.c r8 = r1.c(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4c
            b1.c r9 = r1.f21960c
            r9.c(r5)
            return r8
        L4c:
            r0 = move-exception
            r8 = r0
            b1.c r9 = r1.f21960c
            r9.c(r5)
            throw r8
        L54:
            r0 = move-exception
            r1 = r7
        L56:
            r9 = r0
        L57:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L59
            throw r9
        L59:
            r0 = move-exception
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: k1.C1856a.a(java.lang.Object, int, int, X0.i):Z0.z");
    }

    @Override // X0.k
    public final boolean b(Object obj, i iVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (!((Boolean) iVar.c(AbstractC1862g.f21992b)).booleanValue() && e2.e.z(this.f21959b, byteBuffer) == ImageHeaderParser$ImageType.GIF) {
            return true;
        }
        return false;
    }

    public final i1.c c(ByteBuffer byteBuffer, int i6, int i7, W0.c cVar, i iVar) {
        Bitmap.Config config;
        int highestOneBit;
        int i8 = s1.h.f23986a;
        SystemClock.elapsedRealtimeNanos();
        try {
            W0.b b2 = cVar.b();
            if (b2.f3786c > 0 && b2.f3785b == 0) {
                if (iVar.c(AbstractC1862g.f21991a) == X0.a.f4034l) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                int min = Math.min(b2.g / i7, b2.f3788f / i6);
                if (min == 0) {
                    highestOneBit = 0;
                } else {
                    highestOneBit = Integer.highestOneBit(min);
                }
                int max = Math.max(1, highestOneBit);
                Log.isLoggable("BufferGifDecoder", 2);
                com.bumptech.glide.manager.d dVar = this.f21961d;
                g2.g gVar = this.e;
                dVar.getClass();
                W0.d dVar2 = new W0.d(gVar, b2, byteBuffer, max);
                dVar2.c(config);
                dVar2.f3805k = (dVar2.f3805k + 1) % dVar2.f3806l.f3786c;
                Bitmap b6 = dVar2.b();
                if (b6 == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        SystemClock.elapsedRealtimeNanos();
                        return null;
                    }
                    return null;
                }
                i1.c cVar2 = new i1.c(new C1857b(new C0.d(2, new C1861f(com.bumptech.glide.c.b(this.f21958a), dVar2, i6, i7, b6))), 1);
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    SystemClock.elapsedRealtimeNanos();
                }
                return cVar2;
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}

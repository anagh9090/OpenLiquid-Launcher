package X;

import I0.j;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import r.C2044j;

/* loaded from: classes.dex */
public final class a implements Choreographer.FrameCallback {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g2.e f4000k;

    public a(g2.e eVar) {
        this.f4000k = eVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j6) {
        ArrayList arrayList;
        float f6;
        int i6;
        boolean z5;
        j jVar = (j) this.f4000k.f21497l;
        jVar.getClass();
        long uptimeMillis = SystemClock.uptimeMillis();
        b bVar = (b) jVar.f1536l;
        bVar.getClass();
        long uptimeMillis2 = SystemClock.uptimeMillis();
        int i7 = 0;
        while (true) {
            arrayList = bVar.f4003b;
            if (i7 >= arrayList.size()) {
                break;
            }
            e eVar = (e) arrayList.get(i7);
            if (eVar != null) {
                C2044j c2044j = bVar.f4002a;
                Long l2 = (Long) c2044j.get(eVar);
                if (l2 != null) {
                    if (l2.longValue() < uptimeMillis2) {
                        c2044j.remove(eVar);
                    }
                }
                long j7 = eVar.f4020f;
                if (j7 == 0) {
                    eVar.f4020f = uptimeMillis;
                    eVar.d(eVar.f4017b);
                } else {
                    long j8 = uptimeMillis - j7;
                    eVar.f4020f = uptimeMillis;
                    if (eVar.f4024k != Float.MAX_VALUE) {
                        f fVar = eVar.f4023j;
                        double d6 = fVar.f4031i;
                        long j9 = j8 / 2;
                        d c6 = fVar.c(eVar.f4017b, eVar.f4016a, j9);
                        f fVar2 = eVar.f4023j;
                        fVar2.f4031i = eVar.f4024k;
                        eVar.f4024k = Float.MAX_VALUE;
                        d c7 = fVar2.c(c6.f4006a, c6.f4007b, j9);
                        eVar.f4017b = c7.f4006a;
                        eVar.f4016a = c7.f4007b;
                        f6 = Float.MAX_VALUE;
                    } else {
                        f6 = Float.MAX_VALUE;
                        d c8 = eVar.f4023j.c(eVar.f4017b, eVar.f4016a, j8);
                        eVar.f4017b = c8.f4006a;
                        eVar.f4016a = c8.f4007b;
                    }
                    float max = Math.max(eVar.f4017b, -3.4028235E38f);
                    eVar.f4017b = max;
                    eVar.f4017b = Math.min(max, f6);
                    float f7 = eVar.f4016a;
                    f fVar3 = eVar.f4023j;
                    fVar3.getClass();
                    double abs = Math.abs(f7);
                    i6 = i7;
                    if (abs < fVar3.e && Math.abs(r10 - ((float) fVar3.f4031i)) < fVar3.f4028d) {
                        eVar.f4017b = (float) eVar.f4023j.f4031i;
                        eVar.f4016a = 0.0f;
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    float min = Math.min(eVar.f4017b, f6);
                    eVar.f4017b = min;
                    float max2 = Math.max(min, -3.4028235E38f);
                    eVar.f4017b = max2;
                    eVar.d(max2);
                    if (z5) {
                        eVar.c(false);
                    }
                    i7 = i6 + 1;
                }
            }
            i6 = i7;
            i7 = i6 + 1;
        }
        if (bVar.e) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size) == null) {
                    arrayList.remove(size);
                }
            }
            bVar.e = false;
        }
        if (arrayList.size() > 0) {
            if (bVar.f4005d == null) {
                bVar.f4005d = new g2.e(bVar.f4004c);
            }
            g2.e eVar2 = bVar.f4005d;
            ((Choreographer) eVar2.f21498m).postFrameCallback((a) eVar2.f21499n);
        }
    }
}

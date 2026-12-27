package X4;

import T4.A;
import T4.B;
import T4.G;
import T4.s;
import W4.k;
import androidx.work.impl.constraints.trackers.h;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4087a;

    /* renamed from: b, reason: collision with root package name */
    public final k f4088b;

    /* renamed from: c, reason: collision with root package name */
    public final h f4089c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4090d;
    public final B e;

    /* renamed from: f, reason: collision with root package name */
    public final A f4091f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final int f4092h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4093i;

    /* renamed from: j, reason: collision with root package name */
    public int f4094j;

    public e(ArrayList arrayList, k kVar, h hVar, int i6, B b2, A a6, int i7, int i8, int i9) {
        this.f4087a = arrayList;
        this.f4088b = kVar;
        this.f4089c = hVar;
        this.f4090d = i6;
        this.e = b2;
        this.f4091f = a6;
        this.g = i7;
        this.f4092h = i8;
        this.f4093i = i9;
    }

    public final G a(B b2) {
        return b(b2, this.f4088b, this.f4089c);
    }

    public final G b(B b2, k kVar, h hVar) {
        ArrayList arrayList = this.f4087a;
        int size = arrayList.size();
        int i6 = this.f4090d;
        if (i6 < size) {
            this.f4094j++;
            h hVar2 = this.f4089c;
            if (hVar2 != null && !((b) hVar2.f6661n).h().k(b2.f3316a)) {
                throw new IllegalStateException("network interceptor " + arrayList.get(i6 - 1) + " must retain the same host and port");
            }
            if (hVar2 != null && this.f4094j > 1) {
                throw new IllegalStateException("network interceptor " + arrayList.get(i6 - 1) + " must call proceed() exactly once");
            }
            int i7 = i6 + 1;
            e eVar = new e(arrayList, kVar, hVar, i7, b2, this.f4091f, this.g, this.f4092h, this.f4093i);
            s sVar = (s) arrayList.get(i6);
            G a6 = sVar.a(eVar);
            if (hVar != null && i7 < arrayList.size() && eVar.f4094j != 1) {
                throw new IllegalStateException("network interceptor " + sVar + " must call proceed() exactly once");
            }
            if (a6 != null) {
                if (a6.f3343q != null) {
                    return a6;
                }
                throw new IllegalStateException("interceptor " + sVar + " returned a response with no body");
            }
            throw new NullPointerException("interceptor " + sVar + " returned null");
        }
        throw new AssertionError();
    }
}

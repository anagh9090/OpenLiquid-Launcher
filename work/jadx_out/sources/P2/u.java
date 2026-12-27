package P2;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public float f2490a;

    /* renamed from: b, reason: collision with root package name */
    public float f2491b;

    /* renamed from: c, reason: collision with root package name */
    public float f2492c;

    /* renamed from: d, reason: collision with root package name */
    public float f2493d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f2494f = new ArrayList();
    public final ArrayList g = new ArrayList();

    public u() {
        d(0.0f, 270.0f, 0.0f);
    }

    public final void a(float f6) {
        float f7 = this.f2493d;
        if (f7 != f6) {
            float f8 = ((f6 - f7) + 360.0f) % 360.0f;
            if (f8 > 180.0f) {
                return;
            }
            float f9 = this.f2491b;
            float f10 = this.f2492c;
            q qVar = new q(f9, f10, f9, f10);
            qVar.f2485f = this.f2493d;
            qVar.g = f8;
            this.g.add(new o(qVar));
            this.f2493d = f6;
        }
    }

    public final void b(Matrix matrix, Path path) {
        ArrayList arrayList = this.f2494f;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((s) arrayList.get(i6)).a(matrix, path);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [P2.s, P2.r, java.lang.Object] */
    public final void c(float f6, float f7) {
        ?? sVar = new s();
        sVar.f2486b = f6;
        sVar.f2487c = f7;
        this.f2494f.add(sVar);
        p pVar = new p(sVar, this.f2491b, this.f2492c);
        float b2 = pVar.b() + 270.0f;
        float b6 = pVar.b() + 270.0f;
        a(b2);
        this.g.add(pVar);
        this.f2493d = b6;
        this.f2491b = f6;
        this.f2492c = f7;
    }

    public final void d(float f6, float f7, float f8) {
        this.f2490a = f6;
        this.f2491b = 0.0f;
        this.f2492c = f6;
        this.f2493d = f7;
        this.e = (f7 + f8) % 360.0f;
        this.f2494f.clear();
        this.g.clear();
    }
}

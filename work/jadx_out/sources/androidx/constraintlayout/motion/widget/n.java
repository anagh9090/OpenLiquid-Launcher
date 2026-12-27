package androidx.constraintlayout.motion.widget;

import android.graphics.Rect;
import android.view.View;
import java.util.HashMap;
import java.util.LinkedHashMap;
import v.C2162e;

/* loaded from: classes.dex */
public final class n implements Comparable {

    /* renamed from: m, reason: collision with root package name */
    public int f5501m;

    /* renamed from: k, reason: collision with root package name */
    public float f5499k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    public int f5500l = 0;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedHashMap f5502n = new LinkedHashMap();

    /* renamed from: o, reason: collision with root package name */
    public float f5503o = 1.0f;

    /* renamed from: p, reason: collision with root package name */
    public float f5504p = 0.0f;

    /* renamed from: q, reason: collision with root package name */
    public float f5505q = 0.0f;

    /* renamed from: r, reason: collision with root package name */
    public float f5506r = 0.0f;

    /* renamed from: s, reason: collision with root package name */
    public float f5507s = 1.0f;

    /* renamed from: t, reason: collision with root package name */
    public float f5508t = 1.0f;

    /* renamed from: u, reason: collision with root package name */
    public float f5509u = Float.NaN;

    /* renamed from: v, reason: collision with root package name */
    public float f5510v = Float.NaN;

    /* renamed from: w, reason: collision with root package name */
    public float f5511w = 0.0f;

    /* renamed from: x, reason: collision with root package name */
    public float f5512x = 0.0f;

    /* renamed from: y, reason: collision with root package name */
    public float f5513y = 0.0f;

    /* renamed from: z, reason: collision with root package name */
    public float f5514z = Float.NaN;

    /* renamed from: A, reason: collision with root package name */
    public float f5498A = Float.NaN;

    public static boolean c(float f6, float f7) {
        if (!Float.isNaN(f6) && !Float.isNaN(f7)) {
            if (Math.abs(f6 - f7) > 1.0E-6f) {
                return true;
            }
            return false;
        }
        if (Float.isNaN(f6) != Float.isNaN(f7)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0029. Please report as an issue. */
    public final void a(HashMap hashMap, int i6) {
        for (String str : hashMap.keySet()) {
            y.k kVar = (y.k) hashMap.get(str);
            if (kVar != null) {
                str.getClass();
                float f6 = 1.0f;
                float f7 = 0.0f;
                char c6 = 65535;
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            c6 = 0;
                            break;
                        }
                        break;
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            c6 = 1;
                            break;
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            c6 = 2;
                            break;
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            c6 = 3;
                            break;
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            c6 = 4;
                            break;
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            c6 = 5;
                            break;
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            c6 = 6;
                            break;
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            c6 = 7;
                            break;
                        }
                        break;
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            c6 = '\b';
                            break;
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            c6 = '\t';
                            break;
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            c6 = '\n';
                            break;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            c6 = 11;
                            break;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            c6 = '\f';
                            break;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            c6 = '\r';
                            break;
                        }
                        break;
                }
                switch (c6) {
                    case 0:
                        if (!Float.isNaN(this.f5506r)) {
                            f7 = this.f5506r;
                        }
                        kVar.b(i6, f7);
                        break;
                    case 1:
                        if (!Float.isNaN(this.f5499k)) {
                            f7 = this.f5499k;
                        }
                        kVar.b(i6, f7);
                        break;
                    case 2:
                        if (!Float.isNaN(this.f5511w)) {
                            f7 = this.f5511w;
                        }
                        kVar.b(i6, f7);
                        break;
                    case 3:
                        if (!Float.isNaN(this.f5512x)) {
                            f7 = this.f5512x;
                        }
                        kVar.b(i6, f7);
                        break;
                    case 4:
                        if (!Float.isNaN(this.f5513y)) {
                            f7 = this.f5513y;
                        }
                        kVar.b(i6, f7);
                        break;
                    case 5:
                        if (!Float.isNaN(this.f5498A)) {
                            f7 = this.f5498A;
                        }
                        kVar.b(i6, f7);
                        break;
                    case 6:
                        if (!Float.isNaN(this.f5507s)) {
                            f6 = this.f5507s;
                        }
                        kVar.b(i6, f6);
                        break;
                    case 7:
                        if (!Float.isNaN(this.f5508t)) {
                            f6 = this.f5508t;
                        }
                        kVar.b(i6, f6);
                        break;
                    case '\b':
                        if (!Float.isNaN(this.f5509u)) {
                            f7 = this.f5509u;
                        }
                        kVar.b(i6, f7);
                        break;
                    case '\t':
                        if (!Float.isNaN(this.f5510v)) {
                            f7 = this.f5510v;
                        }
                        kVar.b(i6, f7);
                        break;
                    case '\n':
                        if (!Float.isNaN(this.f5505q)) {
                            f7 = this.f5505q;
                        }
                        kVar.b(i6, f7);
                        break;
                    case 11:
                        if (!Float.isNaN(this.f5504p)) {
                            f7 = this.f5504p;
                        }
                        kVar.b(i6, f7);
                        break;
                    case '\f':
                        if (!Float.isNaN(this.f5514z)) {
                            f7 = this.f5514z;
                        }
                        kVar.b(i6, f7);
                        break;
                    case '\r':
                        if (!Float.isNaN(this.f5503o)) {
                            f6 = this.f5503o;
                        }
                        kVar.b(i6, f6);
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            LinkedHashMap linkedHashMap = this.f5502n;
                            if (linkedHashMap.containsKey(str2)) {
                                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) linkedHashMap.get(str2);
                                if (kVar instanceof y.h) {
                                    ((y.h) kVar).f25087f.append(i6, aVar);
                                    break;
                                } else {
                                    aVar.a();
                                    kVar.toString();
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                }
            }
        }
    }

    public final void b(View view) {
        float alpha;
        this.f5501m = view.getVisibility();
        if (view.getVisibility() != 0) {
            alpha = 0.0f;
        } else {
            alpha = view.getAlpha();
        }
        this.f5503o = alpha;
        this.f5504p = view.getElevation();
        this.f5505q = view.getRotation();
        this.f5506r = view.getRotationX();
        this.f5499k = view.getRotationY();
        this.f5507s = view.getScaleX();
        this.f5508t = view.getScaleY();
        this.f5509u = view.getPivotX();
        this.f5510v = view.getPivotY();
        this.f5511w = view.getTranslationX();
        this.f5512x = view.getTranslationY();
        this.f5513y = view.getTranslationZ();
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((n) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }

    public final void d(Rect rect, androidx.constraintlayout.widget.p pVar, int i6, int i7) {
        float f6;
        rect.width();
        rect.height();
        androidx.constraintlayout.widget.k j6 = pVar.j(i7);
        androidx.constraintlayout.widget.n nVar = j6.f5713c;
        int i8 = nVar.f5797c;
        this.f5500l = i8;
        int i9 = nVar.f5796b;
        this.f5501m = i9;
        if (i9 != 0 && i8 == 0) {
            f6 = 0.0f;
        } else {
            f6 = nVar.f5798d;
        }
        this.f5503o = f6;
        androidx.constraintlayout.widget.o oVar = j6.f5715f;
        boolean z5 = oVar.f5810m;
        this.f5504p = oVar.f5811n;
        this.f5505q = oVar.f5801b;
        this.f5506r = oVar.f5802c;
        this.f5499k = oVar.f5803d;
        this.f5507s = oVar.e;
        this.f5508t = oVar.f5804f;
        this.f5509u = oVar.g;
        this.f5510v = oVar.f5805h;
        this.f5511w = oVar.f5807j;
        this.f5512x = oVar.f5808k;
        this.f5513y = oVar.f5809l;
        androidx.constraintlayout.widget.m mVar = j6.f5714d;
        C2162e.c(mVar.f5787d);
        this.f5514z = mVar.f5789h;
        this.f5498A = j6.f5713c.e;
        for (String str : j6.g.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) j6.g.get(str);
            int a6 = u.f.a(aVar.f5605c);
            if (a6 != 4 && a6 != 5 && a6 != 7) {
                this.f5502n.put(str, aVar);
            }
        }
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        return;
                    }
                }
            }
            float f7 = this.f5505q + 90.0f;
            this.f5505q = f7;
            if (f7 > 180.0f) {
                this.f5505q = f7 - 360.0f;
                return;
            }
            return;
        }
        this.f5505q -= 90.0f;
    }
}

package P2;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import s2.AbstractC2111a;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: m, reason: collision with root package name */
    public static final h f2453m = new h(0.5f);

    /* renamed from: a, reason: collision with root package name */
    public e2.e f2454a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public e2.e f2455b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public e2.e f2456c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public e2.e f2457d = new Object();
    public c e = new a(0.0f);

    /* renamed from: f, reason: collision with root package name */
    public c f2458f = new a(0.0f);
    public c g = new a(0.0f);

    /* renamed from: h, reason: collision with root package name */
    public c f2459h = new a(0.0f);

    /* renamed from: i, reason: collision with root package name */
    public e f2460i = new e(0);

    /* renamed from: j, reason: collision with root package name */
    public e f2461j = new e(0);

    /* renamed from: k, reason: collision with root package name */
    public e f2462k = new e(0);

    /* renamed from: l, reason: collision with root package name */
    public e f2463l = new e(0);

    public static j a(Context context, int i6, int i7, c cVar) {
        if (i7 != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i6);
            i6 = i7;
            context = contextThemeWrapper;
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i6, AbstractC2111a.f23998B);
        try {
            int i8 = obtainStyledAttributes.getInt(0, 0);
            int i9 = obtainStyledAttributes.getInt(3, i8);
            int i10 = obtainStyledAttributes.getInt(4, i8);
            int i11 = obtainStyledAttributes.getInt(2, i8);
            int i12 = obtainStyledAttributes.getInt(1, i8);
            c c6 = c(obtainStyledAttributes, 5, cVar);
            c c7 = c(obtainStyledAttributes, 8, c6);
            c c8 = c(obtainStyledAttributes, 9, c6);
            c c9 = c(obtainStyledAttributes, 7, c6);
            c c10 = c(obtainStyledAttributes, 6, c6);
            j jVar = new j();
            e2.e i13 = e5.b.i(i9);
            jVar.f2443a = i13;
            j.b(i13);
            jVar.e = c7;
            e2.e i14 = e5.b.i(i10);
            jVar.f2444b = i14;
            j.b(i14);
            jVar.f2447f = c8;
            e2.e i15 = e5.b.i(i11);
            jVar.f2445c = i15;
            j.b(i15);
            jVar.g = c9;
            e2.e i16 = e5.b.i(i12);
            jVar.f2446d = i16;
            j.b(i16);
            jVar.f2448h = c10;
            return jVar;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static j b(Context context, AttributeSet attributeSet, int i6, int i7) {
        a aVar = new a(0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC2111a.f24023t, i6, i7);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i6, c cVar) {
        TypedValue peekValue = typedArray.peekValue(i6);
        if (peekValue != null) {
            int i7 = peekValue.type;
            if (i7 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i7 == 6) {
                return new h(peekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z5;
        boolean z6;
        boolean z7;
        if (this.f2463l.getClass().equals(e.class) && this.f2461j.getClass().equals(e.class) && this.f2460i.getClass().equals(e.class) && this.f2462k.getClass().equals(e.class)) {
            z5 = true;
        } else {
            z5 = false;
        }
        float a6 = this.e.a(rectF);
        if (this.f2458f.a(rectF) == a6 && this.f2459h.a(rectF) == a6 && this.g.a(rectF) == a6) {
            z6 = true;
        } else {
            z6 = false;
        }
        if ((this.f2455b instanceof i) && (this.f2454a instanceof i) && (this.f2456c instanceof i) && (this.f2457d instanceof i)) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (!z5 || !z6 || !z7) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, P2.j] */
    public final j e() {
        ?? obj = new Object();
        obj.f2443a = this.f2454a;
        obj.f2444b = this.f2455b;
        obj.f2445c = this.f2456c;
        obj.f2446d = this.f2457d;
        obj.e = this.e;
        obj.f2447f = this.f2458f;
        obj.g = this.g;
        obj.f2448h = this.f2459h;
        obj.f2449i = this.f2460i;
        obj.f2450j = this.f2461j;
        obj.f2451k = this.f2462k;
        obj.f2452l = this.f2463l;
        return obj;
    }
}

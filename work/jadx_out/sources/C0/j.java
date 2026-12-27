package C0;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* loaded from: classes.dex */
public final class j extends m {

    /* renamed from: d, reason: collision with root package name */
    public G.d f679d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public G.d f680f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f681h;

    /* renamed from: i, reason: collision with root package name */
    public float f682i;

    /* renamed from: j, reason: collision with root package name */
    public float f683j;

    /* renamed from: k, reason: collision with root package name */
    public float f684k;

    /* renamed from: l, reason: collision with root package name */
    public Paint.Cap f685l;

    /* renamed from: m, reason: collision with root package name */
    public Paint.Join f686m;

    /* renamed from: n, reason: collision with root package name */
    public float f687n;

    @Override // C0.l
    public final boolean a() {
        if (!this.f680f.b() && !this.f679d.b()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // C0.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(int[] iArr) {
        boolean z5;
        G.d dVar;
        G.d dVar2 = this.f680f;
        boolean z6 = false;
        if (dVar2.b()) {
            ColorStateList colorStateList = (ColorStateList) dVar2.f1220d;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != dVar2.f1218b) {
                dVar2.f1218b = colorForState;
                z5 = true;
                dVar = this.f679d;
                if (dVar.b()) {
                    ColorStateList colorStateList2 = (ColorStateList) dVar.f1220d;
                    int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
                    if (colorForState2 != dVar.f1218b) {
                        dVar.f1218b = colorForState2;
                        z6 = true;
                    }
                }
                return z5 | z6;
            }
        }
        z5 = false;
        dVar = this.f679d;
        if (dVar.b()) {
        }
        return z5 | z6;
    }

    public float getFillAlpha() {
        return this.f681h;
    }

    public int getFillColor() {
        return this.f680f.f1218b;
    }

    public float getStrokeAlpha() {
        return this.g;
    }

    public int getStrokeColor() {
        return this.f679d.f1218b;
    }

    public float getStrokeWidth() {
        return this.e;
    }

    public float getTrimPathEnd() {
        return this.f683j;
    }

    public float getTrimPathOffset() {
        return this.f684k;
    }

    public float getTrimPathStart() {
        return this.f682i;
    }

    public void setFillAlpha(float f6) {
        this.f681h = f6;
    }

    public void setFillColor(int i6) {
        this.f680f.f1218b = i6;
    }

    public void setStrokeAlpha(float f6) {
        this.g = f6;
    }

    public void setStrokeColor(int i6) {
        this.f679d.f1218b = i6;
    }

    public void setStrokeWidth(float f6) {
        this.e = f6;
    }

    public void setTrimPathEnd(float f6) {
        this.f683j = f6;
    }

    public void setTrimPathOffset(float f6) {
        this.f684k = f6;
    }

    public void setTrimPathStart(float f6) {
        this.f682i = f6;
    }
}

package C0;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;
import r.C2039e;

/* loaded from: classes.dex */
public final class k extends l {

    /* renamed from: a, reason: collision with root package name */
    public final Matrix f688a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f689b;

    /* renamed from: c, reason: collision with root package name */
    public float f690c;

    /* renamed from: d, reason: collision with root package name */
    public float f691d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f692f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f693h;

    /* renamed from: i, reason: collision with root package name */
    public float f694i;

    /* renamed from: j, reason: collision with root package name */
    public final Matrix f695j;

    /* renamed from: k, reason: collision with root package name */
    public String f696k;

    public k() {
        this.f688a = new Matrix();
        this.f689b = new ArrayList();
        this.f690c = 0.0f;
        this.f691d = 0.0f;
        this.e = 0.0f;
        this.f692f = 1.0f;
        this.g = 1.0f;
        this.f693h = 0.0f;
        this.f694i = 0.0f;
        this.f695j = new Matrix();
        this.f696k = null;
    }

    @Override // C0.l
    public final boolean a() {
        int i6 = 0;
        while (true) {
            ArrayList arrayList = this.f689b;
            if (i6 >= arrayList.size()) {
                return false;
            }
            if (((l) arrayList.get(i6)).a()) {
                return true;
            }
            i6++;
        }
    }

    @Override // C0.l
    public final boolean b(int[] iArr) {
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            ArrayList arrayList = this.f689b;
            if (i6 < arrayList.size()) {
                z5 |= ((l) arrayList.get(i6)).b(iArr);
                i6++;
            } else {
                return z5;
            }
        }
    }

    public final void c() {
        Matrix matrix = this.f695j;
        matrix.reset();
        matrix.postTranslate(-this.f691d, -this.e);
        matrix.postScale(this.f692f, this.g);
        matrix.postRotate(this.f690c, 0.0f, 0.0f);
        matrix.postTranslate(this.f693h + this.f691d, this.f694i + this.e);
    }

    public String getGroupName() {
        return this.f696k;
    }

    public Matrix getLocalMatrix() {
        return this.f695j;
    }

    public float getPivotX() {
        return this.f691d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.f690c;
    }

    public float getScaleX() {
        return this.f692f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.f693h;
    }

    public float getTranslateY() {
        return this.f694i;
    }

    public void setPivotX(float f6) {
        if (f6 != this.f691d) {
            this.f691d = f6;
            c();
        }
    }

    public void setPivotY(float f6) {
        if (f6 != this.e) {
            this.e = f6;
            c();
        }
    }

    public void setRotation(float f6) {
        if (f6 != this.f690c) {
            this.f690c = f6;
            c();
        }
    }

    public void setScaleX(float f6) {
        if (f6 != this.f692f) {
            this.f692f = f6;
            c();
        }
    }

    public void setScaleY(float f6) {
        if (f6 != this.g) {
            this.g = f6;
            c();
        }
    }

    public void setTranslateX(float f6) {
        if (f6 != this.f693h) {
            this.f693h = f6;
            c();
        }
    }

    public void setTranslateY(float f6) {
        if (f6 != this.f694i) {
            this.f694i = f6;
            c();
        }
    }

    /* JADX WARN: Type inference failed for: r4v5, types: [C0.m, C0.j] */
    public k(k kVar, C2039e c2039e) {
        m mVar;
        this.f688a = new Matrix();
        this.f689b = new ArrayList();
        this.f690c = 0.0f;
        this.f691d = 0.0f;
        this.e = 0.0f;
        this.f692f = 1.0f;
        this.g = 1.0f;
        this.f693h = 0.0f;
        this.f694i = 0.0f;
        Matrix matrix = new Matrix();
        this.f695j = matrix;
        this.f696k = null;
        this.f690c = kVar.f690c;
        this.f691d = kVar.f691d;
        this.e = kVar.e;
        this.f692f = kVar.f692f;
        this.g = kVar.g;
        this.f693h = kVar.f693h;
        this.f694i = kVar.f694i;
        String str = kVar.f696k;
        this.f696k = str;
        if (str != null) {
            c2039e.put(str, this);
        }
        matrix.set(kVar.f695j);
        ArrayList arrayList = kVar.f689b;
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            Object obj = arrayList.get(i6);
            if (obj instanceof k) {
                this.f689b.add(new k((k) obj, c2039e));
            } else {
                if (obj instanceof j) {
                    j jVar = (j) obj;
                    ?? mVar2 = new m(jVar);
                    mVar2.e = 0.0f;
                    mVar2.g = 1.0f;
                    mVar2.f681h = 1.0f;
                    mVar2.f682i = 0.0f;
                    mVar2.f683j = 1.0f;
                    mVar2.f684k = 0.0f;
                    mVar2.f685l = Paint.Cap.BUTT;
                    mVar2.f686m = Paint.Join.MITER;
                    mVar2.f687n = 4.0f;
                    mVar2.f679d = jVar.f679d;
                    mVar2.e = jVar.e;
                    mVar2.g = jVar.g;
                    mVar2.f680f = jVar.f680f;
                    mVar2.f699c = jVar.f699c;
                    mVar2.f681h = jVar.f681h;
                    mVar2.f682i = jVar.f682i;
                    mVar2.f683j = jVar.f683j;
                    mVar2.f684k = jVar.f684k;
                    mVar2.f685l = jVar.f685l;
                    mVar2.f686m = jVar.f686m;
                    mVar2.f687n = jVar.f687n;
                    mVar = mVar2;
                } else if (obj instanceof i) {
                    mVar = new m((i) obj);
                } else {
                    throw new IllegalStateException("Unknown object in the tree!");
                }
                this.f689b.add(mVar);
                Object obj2 = mVar.f698b;
                if (obj2 != null) {
                    c2039e.put(obj2, mVar);
                }
            }
        }
    }
}

package C0;

/* loaded from: classes.dex */
public abstract class m extends l {

    /* renamed from: a, reason: collision with root package name */
    public H.d[] f697a;

    /* renamed from: b, reason: collision with root package name */
    public String f698b;

    /* renamed from: c, reason: collision with root package name */
    public int f699c;

    public m() {
        this.f697a = null;
        this.f699c = 0;
    }

    public H.d[] getPathData() {
        return this.f697a;
    }

    public String getPathName() {
        return this.f698b;
    }

    public void setPathData(H.d[] dVarArr) {
        if (!com.bumptech.glide.d.f(this.f697a, dVarArr)) {
            this.f697a = com.bumptech.glide.d.n(dVarArr);
            return;
        }
        H.d[] dVarArr2 = this.f697a;
        for (int i6 = 0; i6 < dVarArr.length; i6++) {
            dVarArr2[i6].f1416a = dVarArr[i6].f1416a;
            int i7 = 0;
            while (true) {
                float[] fArr = dVarArr[i6].f1417b;
                if (i7 < fArr.length) {
                    dVarArr2[i6].f1417b[i7] = fArr[i7];
                    i7++;
                }
            }
        }
    }

    public m(m mVar) {
        this.f697a = null;
        this.f699c = 0;
        this.f698b = mVar.f698b;
        this.f697a = com.bumptech.glide.d.n(mVar.f697a);
    }
}

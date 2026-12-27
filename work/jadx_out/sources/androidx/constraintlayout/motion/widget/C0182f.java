package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.google.android.gms.internal.ads.C0898l7;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0182f extends AbstractC0178b {
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f5437f = -1;
    public String g = null;

    /* renamed from: h, reason: collision with root package name */
    public float f5438h = Float.NaN;

    /* renamed from: i, reason: collision with root package name */
    public float f5439i = 0.0f;

    /* renamed from: j, reason: collision with root package name */
    public float f5440j = 0.0f;

    /* renamed from: k, reason: collision with root package name */
    public float f5441k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    public int f5442l = -1;

    /* renamed from: m, reason: collision with root package name */
    public float f5443m = Float.NaN;

    /* renamed from: n, reason: collision with root package name */
    public float f5444n = Float.NaN;

    /* renamed from: o, reason: collision with root package name */
    public float f5445o = Float.NaN;

    /* renamed from: p, reason: collision with root package name */
    public float f5446p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    public float f5447q = Float.NaN;

    /* renamed from: r, reason: collision with root package name */
    public float f5448r = Float.NaN;

    /* renamed from: s, reason: collision with root package name */
    public float f5449s = Float.NaN;

    /* renamed from: t, reason: collision with root package name */
    public float f5450t = Float.NaN;

    /* renamed from: u, reason: collision with root package name */
    public float f5451u = Float.NaN;

    /* renamed from: v, reason: collision with root package name */
    public float f5452v = Float.NaN;

    /* renamed from: w, reason: collision with root package name */
    public float f5453w = Float.NaN;

    public C0182f() {
        this.f5421d = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void a(HashMap hashMap) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    /* renamed from: b */
    public final AbstractC0178b clone() {
        C0182f c0182f = new C0182f();
        super.c(this);
        c0182f.e = this.e;
        c0182f.f5437f = this.f5437f;
        c0182f.g = this.g;
        c0182f.f5438h = this.f5438h;
        c0182f.f5439i = this.f5439i;
        c0182f.f5440j = this.f5440j;
        c0182f.f5441k = this.f5441k;
        c0182f.f5442l = this.f5442l;
        c0182f.f5443m = this.f5443m;
        c0182f.f5444n = this.f5444n;
        c0182f.f5445o = this.f5445o;
        c0182f.f5446p = this.f5446p;
        c0182f.f5447q = this.f5447q;
        c0182f.f5448r = this.f5448r;
        c0182f.f5449s = this.f5449s;
        c0182f.f5450t = this.f5450t;
        c0182f.f5451u = this.f5451u;
        c0182f.f5452v = this.f5452v;
        c0182f.f5453w = this.f5453w;
        return c0182f;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.f5443m)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f5444n)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f5445o)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f5447q)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f5448r)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f5449s)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f5450t)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f5446p)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f5451u)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f5452v)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f5453w)) {
            hashSet.add("translationZ");
        }
        if (this.f5421d.size() > 0) {
            Iterator it = this.f5421d.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.t.g);
        SparseIntArray sparseIntArray = AbstractC0181e.f5436a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            SparseIntArray sparseIntArray2 = AbstractC0181e.f5436a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    if (MotionLayout.IS_IN_EDIT_MODE) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f5419b);
                        this.f5419b = resourceId;
                        if (resourceId == -1) {
                            this.f5420c = obtainStyledAttributes.getString(index);
                            break;
                        } else {
                            break;
                        }
                    } else if (obtainStyledAttributes.peekValue(index).type == 3) {
                        this.f5420c = obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        this.f5419b = obtainStyledAttributes.getResourceId(index, this.f5419b);
                        break;
                    }
                case 2:
                    this.f5418a = obtainStyledAttributes.getInt(index, this.f5418a);
                    break;
                case 3:
                    obtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.e = obtainStyledAttributes.getInteger(index, this.e);
                    break;
                case 5:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        this.g = obtainStyledAttributes.getString(index);
                        this.f5437f = 7;
                        break;
                    } else {
                        this.f5437f = obtainStyledAttributes.getInt(index, this.f5437f);
                        break;
                    }
                case 6:
                    this.f5438h = obtainStyledAttributes.getFloat(index, this.f5438h);
                    break;
                case 7:
                    if (obtainStyledAttributes.peekValue(index).type == 5) {
                        this.f5439i = obtainStyledAttributes.getDimension(index, this.f5439i);
                        break;
                    } else {
                        this.f5439i = obtainStyledAttributes.getFloat(index, this.f5439i);
                        break;
                    }
                case 8:
                    this.f5442l = obtainStyledAttributes.getInt(index, this.f5442l);
                    break;
                case 9:
                    this.f5443m = obtainStyledAttributes.getFloat(index, this.f5443m);
                    break;
                case 10:
                    this.f5444n = obtainStyledAttributes.getDimension(index, this.f5444n);
                    break;
                case 11:
                    this.f5445o = obtainStyledAttributes.getFloat(index, this.f5445o);
                    break;
                case 12:
                    this.f5447q = obtainStyledAttributes.getFloat(index, this.f5447q);
                    break;
                case 13:
                    this.f5448r = obtainStyledAttributes.getFloat(index, this.f5448r);
                    break;
                case 14:
                    this.f5446p = obtainStyledAttributes.getFloat(index, this.f5446p);
                    break;
                case 15:
                    this.f5449s = obtainStyledAttributes.getFloat(index, this.f5449s);
                    break;
                case 16:
                    this.f5450t = obtainStyledAttributes.getFloat(index, this.f5450t);
                    break;
                case 17:
                    this.f5451u = obtainStyledAttributes.getDimension(index, this.f5451u);
                    break;
                case 18:
                    this.f5452v = obtainStyledAttributes.getDimension(index, this.f5452v);
                    break;
                case 19:
                    this.f5453w = obtainStyledAttributes.getDimension(index, this.f5453w);
                    break;
                case 20:
                    this.f5441k = obtainStyledAttributes.getFloat(index, this.f5441k);
                    break;
                case C0898l7.zzm /* 21 */:
                    this.f5440j = obtainStyledAttributes.getFloat(index, this.f5440j) / 360.0f;
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }

    public final void g(HashMap hashMap) {
        char c6;
        float f6;
        float f7;
        y.f fVar;
        y.f fVar2;
        int i6 = 2;
        int i7 = 7;
        for (String str : hashMap.keySet()) {
            if (str.startsWith("CUSTOM")) {
                androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f5421d.get(str.substring(i7));
                if (aVar != null && aVar.f5605c == i6 && (fVar2 = (y.f) hashMap.get(str)) != null) {
                    int i8 = this.f5418a;
                    int i9 = this.f5437f;
                    String str2 = this.g;
                    int i10 = this.f5442l;
                    fVar2.f25085f.add(new v.g(this.f5438h, this.f5439i, this.f5440j, aVar.a(), i8));
                    if (i10 != -1) {
                        fVar2.e = i10;
                    }
                    fVar2.f25083c = i9;
                    fVar2.d(aVar);
                    fVar2.f25084d = str2;
                }
            } else {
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
                    case -40300674:
                        if (str.equals("rotation")) {
                            c6 = '\b';
                            break;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            c6 = '\t';
                            break;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            c6 = '\n';
                            break;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            c6 = 11;
                            break;
                        }
                        break;
                    case 156108012:
                        if (str.equals("waveOffset")) {
                            c6 = '\f';
                            break;
                        }
                        break;
                    case 1530034690:
                        if (str.equals("wavePhase")) {
                            c6 = '\r';
                            break;
                        }
                        break;
                }
                c6 = 65535;
                switch (c6) {
                    case 0:
                        f6 = this.f5447q;
                        break;
                    case 1:
                        f6 = this.f5448r;
                        break;
                    case 2:
                        f6 = this.f5451u;
                        break;
                    case 3:
                        f6 = this.f5452v;
                        break;
                    case 4:
                        f6 = this.f5453w;
                        break;
                    case 5:
                        f6 = this.f5441k;
                        break;
                    case 6:
                        f6 = this.f5449s;
                        break;
                    case 7:
                        f6 = this.f5450t;
                        break;
                    case '\b':
                        f6 = this.f5445o;
                        break;
                    case '\t':
                        f6 = this.f5444n;
                        break;
                    case '\n':
                        f6 = this.f5446p;
                        break;
                    case 11:
                        f6 = this.f5443m;
                        break;
                    case '\f':
                        f6 = this.f5439i;
                        break;
                    case '\r':
                        f6 = this.f5440j;
                        break;
                    default:
                        str.startsWith("CUSTOM");
                        f7 = Float.NaN;
                        break;
                }
                f7 = f6;
                if (!Float.isNaN(f7) && (fVar = (y.f) hashMap.get(str)) != null) {
                    int i11 = this.f5418a;
                    int i12 = this.f5437f;
                    String str3 = this.g;
                    int i13 = this.f5442l;
                    fVar.f25085f.add(new v.g(this.f5438h, this.f5439i, this.f5440j, f7, i11));
                    if (i13 != -1) {
                        fVar.e = i13;
                    }
                    fVar.f25083c = i12;
                    fVar.f25084d = str3;
                }
            }
            i6 = 2;
            i7 = 7;
        }
    }
}

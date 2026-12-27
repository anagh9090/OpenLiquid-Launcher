package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.motion.widget.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0180d extends AbstractC0178b {
    public int e = -1;

    /* renamed from: f, reason: collision with root package name */
    public float f5423f = Float.NaN;
    public float g = Float.NaN;

    /* renamed from: h, reason: collision with root package name */
    public float f5424h = Float.NaN;

    /* renamed from: i, reason: collision with root package name */
    public float f5425i = Float.NaN;

    /* renamed from: j, reason: collision with root package name */
    public float f5426j = Float.NaN;

    /* renamed from: k, reason: collision with root package name */
    public float f5427k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    public float f5428l = Float.NaN;

    /* renamed from: m, reason: collision with root package name */
    public float f5429m = Float.NaN;

    /* renamed from: n, reason: collision with root package name */
    public float f5430n = Float.NaN;

    /* renamed from: o, reason: collision with root package name */
    public float f5431o = Float.NaN;

    /* renamed from: p, reason: collision with root package name */
    public float f5432p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    public float f5433q = Float.NaN;

    /* renamed from: r, reason: collision with root package name */
    public float f5434r = Float.NaN;

    /* renamed from: s, reason: collision with root package name */
    public float f5435s = Float.NaN;

    public C0180d() {
        this.f5421d = new HashMap();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0043. Please report as an issue. */
    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void a(HashMap hashMap) {
        for (String str : hashMap.keySet()) {
            y.k kVar = (y.k) hashMap.get(str);
            if (kVar != null) {
                if (str.startsWith("CUSTOM")) {
                    androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f5421d.get(str.substring(7));
                    if (aVar != null) {
                        ((y.h) kVar).f25087f.append(this.f5418a, aVar);
                    }
                } else {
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
                            if (Float.isNaN(this.f5425i)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5425i);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f5426j)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5426j);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f5432p)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5432p);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f5433q)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5433q);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f5434r)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5434r);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f5435s)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5435s);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f5430n)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5430n);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f5431o)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5431o);
                                break;
                            }
                        case '\b':
                            if (Float.isNaN(this.f5425i)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5427k);
                                break;
                            }
                        case '\t':
                            if (Float.isNaN(this.f5426j)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5428l);
                                break;
                            }
                        case '\n':
                            if (Float.isNaN(this.f5424h)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5424h);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.g)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.g);
                                break;
                            }
                        case '\f':
                            if (Float.isNaN(this.f5429m)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5429m);
                                break;
                            }
                        case '\r':
                            if (Float.isNaN(this.f5423f)) {
                                break;
                            } else {
                                kVar.b(this.f5418a, this.f5423f);
                                break;
                            }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC0178b clone() {
        C0180d c0180d = new C0180d();
        super.c(this);
        c0180d.e = this.e;
        c0180d.f5423f = this.f5423f;
        c0180d.g = this.g;
        c0180d.f5424h = this.f5424h;
        c0180d.f5425i = this.f5425i;
        c0180d.f5426j = this.f5426j;
        c0180d.f5427k = this.f5427k;
        c0180d.f5428l = this.f5428l;
        c0180d.f5429m = this.f5429m;
        c0180d.f5430n = this.f5430n;
        c0180d.f5431o = this.f5431o;
        c0180d.f5432p = this.f5432p;
        c0180d.f5433q = this.f5433q;
        c0180d.f5434r = this.f5434r;
        c0180d.f5435s = this.f5435s;
        return c0180d;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.f5423f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f5424h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f5425i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f5426j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f5427k)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f5428l)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f5432p)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f5433q)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f5434r)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f5429m)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f5430n)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f5431o)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f5435s)) {
            hashSet.add("progress");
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.t.f5824f);
        SparseIntArray sparseIntArray = AbstractC0179c.f5422a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            SparseIntArray sparseIntArray2 = AbstractC0179c.f5422a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f5423f = obtainStyledAttributes.getFloat(index, this.f5423f);
                    break;
                case 2:
                    this.g = obtainStyledAttributes.getDimension(index, this.g);
                    break;
                case 3:
                case 11:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f5424h = obtainStyledAttributes.getFloat(index, this.f5424h);
                    break;
                case 5:
                    this.f5425i = obtainStyledAttributes.getFloat(index, this.f5425i);
                    break;
                case 6:
                    this.f5426j = obtainStyledAttributes.getFloat(index, this.f5426j);
                    break;
                case 7:
                    this.f5430n = obtainStyledAttributes.getFloat(index, this.f5430n);
                    break;
                case 8:
                    this.f5429m = obtainStyledAttributes.getFloat(index, this.f5429m);
                    break;
                case 9:
                    obtainStyledAttributes.getString(index);
                    break;
                case 10:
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
                case 12:
                    this.f5418a = obtainStyledAttributes.getInt(index, this.f5418a);
                    break;
                case 13:
                    this.e = obtainStyledAttributes.getInteger(index, this.e);
                    break;
                case 14:
                    this.f5431o = obtainStyledAttributes.getFloat(index, this.f5431o);
                    break;
                case 15:
                    this.f5432p = obtainStyledAttributes.getDimension(index, this.f5432p);
                    break;
                case 16:
                    this.f5433q = obtainStyledAttributes.getDimension(index, this.f5433q);
                    break;
                case 17:
                    this.f5434r = obtainStyledAttributes.getDimension(index, this.f5434r);
                    break;
                case 18:
                    this.f5435s = obtainStyledAttributes.getFloat(index, this.f5435s);
                    break;
                case 19:
                    this.f5427k = obtainStyledAttributes.getDimension(index, this.f5427k);
                    break;
                case 20:
                    this.f5428l = obtainStyledAttributes.getDimension(index, this.f5428l);
                    break;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void f(HashMap hashMap) {
        if (this.e != -1) {
            if (!Float.isNaN(this.f5423f)) {
                hashMap.put("alpha", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.g)) {
                hashMap.put("elevation", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5424h)) {
                hashMap.put("rotation", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5425i)) {
                hashMap.put("rotationX", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5426j)) {
                hashMap.put("rotationY", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5427k)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5428l)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5432p)) {
                hashMap.put("translationX", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5433q)) {
                hashMap.put("translationY", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5434r)) {
                hashMap.put("translationZ", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5429m)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5430n)) {
                hashMap.put("scaleX", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5431o)) {
                hashMap.put("scaleY", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5435s)) {
                hashMap.put("progress", Integer.valueOf(this.e));
            }
            if (this.f5421d.size() > 0) {
                Iterator it = this.f5421d.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put("CUSTOM," + ((String) it.next()), Integer.valueOf(this.e));
                }
            }
        }
    }
}

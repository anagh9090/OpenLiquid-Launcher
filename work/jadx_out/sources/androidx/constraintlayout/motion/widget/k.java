package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import com.google.android.gms.internal.ads.C0898l7;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class k extends AbstractC0178b {
    public int e = -1;

    /* renamed from: f, reason: collision with root package name */
    public float f5465f = Float.NaN;
    public float g = Float.NaN;

    /* renamed from: h, reason: collision with root package name */
    public float f5466h = Float.NaN;

    /* renamed from: i, reason: collision with root package name */
    public float f5467i = Float.NaN;

    /* renamed from: j, reason: collision with root package name */
    public float f5468j = Float.NaN;

    /* renamed from: k, reason: collision with root package name */
    public float f5469k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    public float f5470l = Float.NaN;

    /* renamed from: m, reason: collision with root package name */
    public float f5471m = Float.NaN;

    /* renamed from: n, reason: collision with root package name */
    public float f5472n = Float.NaN;

    /* renamed from: o, reason: collision with root package name */
    public float f5473o = Float.NaN;

    /* renamed from: p, reason: collision with root package name */
    public float f5474p = Float.NaN;

    /* renamed from: q, reason: collision with root package name */
    public float f5475q = Float.NaN;

    /* renamed from: r, reason: collision with root package name */
    public int f5476r = 0;

    /* renamed from: s, reason: collision with root package name */
    public float f5477s = Float.NaN;

    /* renamed from: t, reason: collision with root package name */
    public float f5478t = 0.0f;

    public k() {
        this.f5421d = new HashMap();
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void a(HashMap hashMap) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    /* renamed from: b */
    public final AbstractC0178b clone() {
        k kVar = new k();
        super.c(this);
        kVar.e = this.e;
        kVar.f5476r = this.f5476r;
        kVar.f5477s = this.f5477s;
        kVar.f5478t = this.f5478t;
        kVar.f5475q = this.f5475q;
        kVar.f5465f = this.f5465f;
        kVar.g = this.g;
        kVar.f5466h = this.f5466h;
        kVar.f5469k = this.f5469k;
        kVar.f5467i = this.f5467i;
        kVar.f5468j = this.f5468j;
        kVar.f5470l = this.f5470l;
        kVar.f5471m = this.f5471m;
        kVar.f5472n = this.f5472n;
        kVar.f5473o = this.f5473o;
        kVar.f5474p = this.f5474p;
        return kVar;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void d(HashSet hashSet) {
        if (!Float.isNaN(this.f5465f)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.g)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f5466h)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f5467i)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f5468j)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f5472n)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f5473o)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f5474p)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f5469k)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f5470l)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f5471m)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f5475q)) {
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.t.f5826i);
        SparseIntArray sparseIntArray = j.f5464a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            SparseIntArray sparseIntArray2 = j.f5464a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f5465f = obtainStyledAttributes.getFloat(index, this.f5465f);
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
                    this.f5466h = obtainStyledAttributes.getFloat(index, this.f5466h);
                    break;
                case 5:
                    this.f5467i = obtainStyledAttributes.getFloat(index, this.f5467i);
                    break;
                case 6:
                    this.f5468j = obtainStyledAttributes.getFloat(index, this.f5468j);
                    break;
                case 7:
                    this.f5470l = obtainStyledAttributes.getFloat(index, this.f5470l);
                    break;
                case 8:
                    this.f5469k = obtainStyledAttributes.getFloat(index, this.f5469k);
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
                    this.f5471m = obtainStyledAttributes.getFloat(index, this.f5471m);
                    break;
                case 15:
                    this.f5472n = obtainStyledAttributes.getDimension(index, this.f5472n);
                    break;
                case 16:
                    this.f5473o = obtainStyledAttributes.getDimension(index, this.f5473o);
                    break;
                case 17:
                    this.f5474p = obtainStyledAttributes.getDimension(index, this.f5474p);
                    break;
                case 18:
                    this.f5475q = obtainStyledAttributes.getFloat(index, this.f5475q);
                    break;
                case 19:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        this.f5476r = 7;
                        break;
                    } else {
                        this.f5476r = obtainStyledAttributes.getInt(index, this.f5476r);
                        break;
                    }
                case 20:
                    this.f5477s = obtainStyledAttributes.getFloat(index, this.f5477s);
                    break;
                case C0898l7.zzm /* 21 */:
                    if (obtainStyledAttributes.peekValue(index).type == 5) {
                        this.f5478t = obtainStyledAttributes.getDimension(index, this.f5478t);
                        break;
                    } else {
                        this.f5478t = obtainStyledAttributes.getFloat(index, this.f5478t);
                        break;
                    }
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void f(HashMap hashMap) {
        if (this.e != -1) {
            if (!Float.isNaN(this.f5465f)) {
                hashMap.put("alpha", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.g)) {
                hashMap.put("elevation", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5466h)) {
                hashMap.put("rotation", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5467i)) {
                hashMap.put("rotationX", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5468j)) {
                hashMap.put("rotationY", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5472n)) {
                hashMap.put("translationX", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5473o)) {
                hashMap.put("translationY", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5474p)) {
                hashMap.put("translationZ", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5469k)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5470l)) {
                hashMap.put("scaleX", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5470l)) {
                hashMap.put("scaleY", Integer.valueOf(this.e));
            }
            if (!Float.isNaN(this.f5475q)) {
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

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0060. Please report as an issue. */
    public final void g(HashMap hashMap) {
        for (String str : hashMap.keySet()) {
            y.q qVar = (y.q) hashMap.get(str);
            if (qVar != null) {
                if (str.startsWith("CUSTOM")) {
                    androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f5421d.get(str.substring(7));
                    if (aVar != null) {
                        y.n nVar = (y.n) qVar;
                        int i6 = this.f5418a;
                        float f6 = this.f5477s;
                        int i7 = this.f5476r;
                        float f7 = this.f5478t;
                        nVar.f25099l.append(i6, aVar);
                        nVar.f25100m.append(i6, new float[]{f6, f7});
                        nVar.f25104b = Math.max(nVar.f25104b, i7);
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
                    }
                    switch (c6) {
                        case 0:
                            if (Float.isNaN(this.f5467i)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5467i, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f5468j)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5468j, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f5472n)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5472n, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f5473o)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5473o, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f5474p)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5474p, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f5475q)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5475q, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f5470l)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5470l, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f5471m)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5471m, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case '\b':
                            if (Float.isNaN(this.f5466h)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5466h, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case '\t':
                            if (Float.isNaN(this.g)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.g, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case '\n':
                            if (Float.isNaN(this.f5469k)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5469k, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f5465f)) {
                                break;
                            } else {
                                qVar.c(this.f5418a, this.f5465f, this.f5477s, this.f5476r, this.f5478t);
                                break;
                            }
                    }
                }
            }
        }
    }
}

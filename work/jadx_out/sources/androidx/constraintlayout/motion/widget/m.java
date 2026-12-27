package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
public final class m extends AbstractC0178b {

    /* renamed from: w, reason: collision with root package name */
    public float f5496w;
    public float e = 0.1f;

    /* renamed from: f, reason: collision with root package name */
    public int f5480f = -1;
    public int g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f5481h = -1;

    /* renamed from: i, reason: collision with root package name */
    public RectF f5482i = new RectF();

    /* renamed from: j, reason: collision with root package name */
    public RectF f5483j = new RectF();

    /* renamed from: k, reason: collision with root package name */
    public HashMap f5484k = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public String f5485l = null;

    /* renamed from: m, reason: collision with root package name */
    public int f5486m = -1;

    /* renamed from: n, reason: collision with root package name */
    public String f5487n = null;

    /* renamed from: o, reason: collision with root package name */
    public String f5488o = null;

    /* renamed from: p, reason: collision with root package name */
    public int f5489p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f5490q = -1;

    /* renamed from: r, reason: collision with root package name */
    public View f5491r = null;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5492s = true;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5493t = true;

    /* renamed from: u, reason: collision with root package name */
    public boolean f5494u = true;

    /* renamed from: v, reason: collision with root package name */
    public float f5495v = Float.NaN;

    /* renamed from: x, reason: collision with root package name */
    public boolean f5497x = false;

    public m() {
        this.f5421d = new HashMap();
    }

    public static void i(RectF rectF, View view, boolean z5) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z5) {
            view.getMatrix().mapRect(rectF);
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void a(HashMap hashMap) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    /* renamed from: b */
    public final AbstractC0178b clone() {
        m mVar = new m();
        super.c(this);
        mVar.f5485l = this.f5485l;
        mVar.f5486m = this.f5486m;
        mVar.f5487n = this.f5487n;
        mVar.f5488o = this.f5488o;
        mVar.f5489p = this.f5489p;
        mVar.f5490q = this.f5490q;
        mVar.f5491r = this.f5491r;
        mVar.e = this.e;
        mVar.f5492s = this.f5492s;
        mVar.f5493t = this.f5493t;
        mVar.f5494u = this.f5494u;
        mVar.f5495v = this.f5495v;
        mVar.f5496w = this.f5496w;
        mVar.f5497x = this.f5497x;
        mVar.f5482i = this.f5482i;
        mVar.f5483j = this.f5483j;
        mVar.f5484k = this.f5484k;
        return mVar;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void d(HashSet hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.t.f5827j);
        SparseIntArray sparseIntArray = l.f5479a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            SparseIntArray sparseIntArray2 = l.f5479a;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f5487n = obtainStyledAttributes.getString(index);
                    break;
                case 2:
                    this.f5488o = obtainStyledAttributes.getString(index);
                    break;
                case 3:
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f5485l = obtainStyledAttributes.getString(index);
                    break;
                case 5:
                    this.e = obtainStyledAttributes.getFloat(index, this.e);
                    break;
                case 6:
                    this.f5489p = obtainStyledAttributes.getResourceId(index, this.f5489p);
                    break;
                case 7:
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
                case 8:
                    int integer = obtainStyledAttributes.getInteger(index, this.f5418a);
                    this.f5418a = integer;
                    this.f5495v = (integer + 0.5f) / 100.0f;
                    break;
                case 9:
                    this.f5490q = obtainStyledAttributes.getResourceId(index, this.f5490q);
                    break;
                case 10:
                    this.f5497x = obtainStyledAttributes.getBoolean(index, this.f5497x);
                    break;
                case 11:
                    this.f5486m = obtainStyledAttributes.getResourceId(index, this.f5486m);
                    break;
                case 12:
                    this.f5481h = obtainStyledAttributes.getResourceId(index, this.f5481h);
                    break;
                case 13:
                    this.f5480f = obtainStyledAttributes.getResourceId(index, this.f5480f);
                    break;
                case 14:
                    this.g = obtainStyledAttributes.getResourceId(index, this.g);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, float f6) {
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        View findViewById;
        boolean z10;
        if (this.f5490q != -1) {
            if (this.f5491r == null) {
                this.f5491r = ((ViewGroup) view.getParent()).findViewById(this.f5490q);
            }
            i(this.f5482i, this.f5491r, this.f5497x);
            i(this.f5483j, view, this.f5497x);
            if (this.f5482i.intersect(this.f5483j)) {
                if (this.f5492s) {
                    this.f5492s = false;
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (this.f5494u) {
                    this.f5494u = false;
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.f5493t = true;
                z9 = z10;
                z7 = false;
            } else {
                if (!this.f5492s) {
                    this.f5492s = true;
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (this.f5493t) {
                    this.f5493t = false;
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.f5494u = true;
                z9 = false;
            }
        } else {
            if (this.f5492s) {
                float f7 = this.f5495v;
                if ((this.f5496w - f7) * (f6 - f7) < 0.0f) {
                    this.f5492s = false;
                    z5 = true;
                    if (!this.f5493t) {
                        float f8 = this.f5495v;
                        float f9 = f6 - f8;
                        if ((this.f5496w - f8) * f9 < 0.0f && f9 < 0.0f) {
                            this.f5493t = false;
                            z6 = true;
                            if (this.f5494u) {
                                float f10 = this.f5495v;
                                float f11 = f6 - f10;
                                if ((this.f5496w - f10) * f11 < 0.0f && f11 > 0.0f) {
                                    this.f5494u = false;
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                boolean z11 = z6;
                                z9 = z8;
                                z7 = z11;
                            } else {
                                if (Math.abs(f6 - this.f5495v) > this.e) {
                                    this.f5494u = true;
                                }
                                z7 = z6;
                                z9 = false;
                            }
                        }
                    } else if (Math.abs(f6 - this.f5495v) > this.e) {
                        this.f5493t = true;
                    }
                    z6 = false;
                    if (this.f5494u) {
                    }
                }
            } else if (Math.abs(f6 - this.f5495v) > this.e) {
                this.f5492s = true;
            }
            z5 = false;
            if (!this.f5493t) {
            }
            z6 = false;
            if (this.f5494u) {
            }
        }
        this.f5496w = f6;
        if (z7 || z5 || z9) {
            ((MotionLayout) view.getParent()).fireTrigger(this.f5489p, z9, f6);
        }
        if (this.f5486m == -1) {
            findViewById = view;
        } else {
            findViewById = ((MotionLayout) view.getParent()).findViewById(this.f5486m);
        }
        if (z7) {
            String str = this.f5487n;
            if (str != null) {
                h(findViewById, str);
            }
            if (this.f5480f != -1) {
                ((MotionLayout) view.getParent()).viewTransition(this.f5480f, findViewById);
            }
        }
        if (z9) {
            String str2 = this.f5488o;
            if (str2 != null) {
                h(findViewById, str2);
            }
            if (this.g != -1) {
                ((MotionLayout) view.getParent()).viewTransition(this.g, findViewById);
            }
        }
        if (z5) {
            String str3 = this.f5485l;
            if (str3 != null) {
                h(findViewById, str3);
            }
            if (this.f5481h != -1) {
                ((MotionLayout) view.getParent()).viewTransition(this.f5481h, findViewById);
            }
        }
    }

    public final void h(View view, String str) {
        Method method;
        boolean z5;
        if (str != null) {
            if (str.startsWith(".")) {
                if (str.length() == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (!z5) {
                    str = str.substring(1).toLowerCase(Locale.ROOT);
                }
                for (String str2 : this.f5421d.keySet()) {
                    String lowerCase = str2.toLowerCase(Locale.ROOT);
                    if (z5 || lowerCase.matches(str)) {
                        androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) this.f5421d.get(str2);
                        if (aVar != null) {
                            Class<?> cls = view.getClass();
                            boolean z6 = aVar.f5603a;
                            String str3 = aVar.f5604b;
                            if (!z6) {
                                str3 = "set" + str3;
                            }
                            try {
                                int a6 = u.f.a(aVar.f5605c);
                                Class<?> cls2 = Integer.TYPE;
                                Class<?> cls3 = Float.TYPE;
                                switch (a6) {
                                    case 0:
                                    case 7:
                                        cls.getMethod(str3, cls2).invoke(view, Integer.valueOf(aVar.f5606d));
                                        break;
                                    case 1:
                                        cls.getMethod(str3, cls3).invoke(view, Float.valueOf(aVar.e));
                                        break;
                                    case 2:
                                        cls.getMethod(str3, cls2).invoke(view, Integer.valueOf(aVar.f5608h));
                                        break;
                                    case 3:
                                        Method method2 = cls.getMethod(str3, Drawable.class);
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(aVar.f5608h);
                                        method2.invoke(view, colorDrawable);
                                        break;
                                    case 4:
                                        cls.getMethod(str3, CharSequence.class).invoke(view, aVar.f5607f);
                                        break;
                                    case 5:
                                        cls.getMethod(str3, Boolean.TYPE).invoke(view, Boolean.valueOf(aVar.g));
                                        break;
                                    case 6:
                                        cls.getMethod(str3, cls3).invoke(view, Float.valueOf(aVar.e));
                                        break;
                                }
                            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                return;
            }
            if (this.f5484k.containsKey(str)) {
                method = (Method) this.f5484k.get(str);
                if (method == null) {
                    return;
                }
            } else {
                method = null;
            }
            if (method == null) {
                try {
                    method = view.getClass().getMethod(str, null);
                    this.f5484k.put(str, method);
                } catch (NoSuchMethodException unused2) {
                    this.f5484k.put(str, null);
                    view.getClass();
                    com.bumptech.glide.d.v(view);
                    return;
                }
            }
            try {
                method.invoke(view, null);
            } catch (Exception unused3) {
                view.getClass();
                com.bumptech.glide.d.v(view);
            }
        }
    }
}

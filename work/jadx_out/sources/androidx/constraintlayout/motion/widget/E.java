package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: E, reason: collision with root package name */
    public static final float[][] f5358E = {new float[]{0.5f, 0.0f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}, new float[]{0.5f, 1.0f}, new float[]{0.5f, 0.5f}, new float[]{0.0f, 0.5f}, new float[]{1.0f, 0.5f}};

    /* renamed from: F, reason: collision with root package name */
    public static final float[][] f5359F = {new float[]{0.0f, -1.0f}, new float[]{0.0f, 1.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}, new float[]{-1.0f, 0.0f}, new float[]{1.0f, 0.0f}};

    /* renamed from: A, reason: collision with root package name */
    public final float f5360A;

    /* renamed from: B, reason: collision with root package name */
    public final float f5361B;

    /* renamed from: C, reason: collision with root package name */
    public final int f5362C;

    /* renamed from: D, reason: collision with root package name */
    public final int f5363D;

    /* renamed from: a, reason: collision with root package name */
    public final int f5364a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5365b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5366c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5367d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f5368f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f5369h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5370i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f5371j;

    /* renamed from: k, reason: collision with root package name */
    public float f5372k;

    /* renamed from: l, reason: collision with root package name */
    public float f5373l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5374m = false;

    /* renamed from: n, reason: collision with root package name */
    public final float[] f5375n = new float[2];

    /* renamed from: o, reason: collision with root package name */
    public final int[] f5376o = new int[2];

    /* renamed from: p, reason: collision with root package name */
    public float f5377p;

    /* renamed from: q, reason: collision with root package name */
    public float f5378q;

    /* renamed from: r, reason: collision with root package name */
    public final MotionLayout f5379r;

    /* renamed from: s, reason: collision with root package name */
    public final float f5380s;

    /* renamed from: t, reason: collision with root package name */
    public final float f5381t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f5382u;

    /* renamed from: v, reason: collision with root package name */
    public final float f5383v;

    /* renamed from: w, reason: collision with root package name */
    public final int f5384w;

    /* renamed from: x, reason: collision with root package name */
    public final float f5385x;

    /* renamed from: y, reason: collision with root package name */
    public final float f5386y;

    /* renamed from: z, reason: collision with root package name */
    public final float f5387z;

    public E(Context context, MotionLayout motionLayout, XmlResourceParser xmlResourceParser) {
        this.f5364a = 0;
        this.f5365b = 0;
        this.f5366c = 0;
        this.f5367d = -1;
        this.e = -1;
        this.f5368f = -1;
        this.g = 0.5f;
        this.f5369h = 0.5f;
        this.f5370i = -1;
        this.f5371j = false;
        this.f5372k = 0.0f;
        this.f5373l = 1.0f;
        this.f5380s = 4.0f;
        this.f5381t = 1.2f;
        this.f5382u = true;
        this.f5383v = 1.0f;
        this.f5384w = 0;
        this.f5385x = 10.0f;
        this.f5386y = 10.0f;
        this.f5387z = 1.0f;
        this.f5360A = Float.NaN;
        this.f5361B = Float.NaN;
        this.f5362C = 0;
        this.f5363D = 0;
        this.f5379r = motionLayout;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), androidx.constraintlayout.widget.t.f5833p);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            if (index == 16) {
                this.f5367d = obtainStyledAttributes.getResourceId(index, this.f5367d);
            } else if (index == 17) {
                int i7 = obtainStyledAttributes.getInt(index, this.f5364a);
                this.f5364a = i7;
                float[] fArr = f5358E[i7];
                this.f5369h = fArr[0];
                this.g = fArr[1];
            } else if (index == 1) {
                int i8 = obtainStyledAttributes.getInt(index, this.f5365b);
                this.f5365b = i8;
                if (i8 < 6) {
                    float[] fArr2 = f5359F[i8];
                    this.f5372k = fArr2[0];
                    this.f5373l = fArr2[1];
                } else {
                    this.f5373l = Float.NaN;
                    this.f5372k = Float.NaN;
                    this.f5371j = true;
                }
            } else if (index == 6) {
                this.f5380s = obtainStyledAttributes.getFloat(index, this.f5380s);
            } else if (index == 5) {
                this.f5381t = obtainStyledAttributes.getFloat(index, this.f5381t);
            } else if (index == 7) {
                this.f5382u = obtainStyledAttributes.getBoolean(index, this.f5382u);
            } else if (index == 2) {
                this.f5383v = obtainStyledAttributes.getFloat(index, this.f5383v);
            } else if (index == 3) {
                this.f5385x = obtainStyledAttributes.getFloat(index, this.f5385x);
            } else if (index == 18) {
                this.e = obtainStyledAttributes.getResourceId(index, this.e);
            } else if (index == 9) {
                this.f5366c = obtainStyledAttributes.getInt(index, this.f5366c);
            } else if (index == 8) {
                this.f5384w = obtainStyledAttributes.getInteger(index, 0);
            } else if (index == 4) {
                this.f5368f = obtainStyledAttributes.getResourceId(index, 0);
            } else if (index == 10) {
                this.f5370i = obtainStyledAttributes.getResourceId(index, this.f5370i);
            } else if (index == 12) {
                this.f5386y = obtainStyledAttributes.getFloat(index, this.f5386y);
            } else if (index == 13) {
                this.f5387z = obtainStyledAttributes.getFloat(index, this.f5387z);
            } else if (index == 14) {
                this.f5360A = obtainStyledAttributes.getFloat(index, this.f5360A);
            } else if (index == 15) {
                this.f5361B = obtainStyledAttributes.getFloat(index, this.f5361B);
            } else if (index == 11) {
                this.f5362C = obtainStyledAttributes.getInt(index, this.f5362C);
            } else if (index == 0) {
                this.f5363D = obtainStyledAttributes.getInt(index, this.f5363D);
            }
        }
        obtainStyledAttributes.recycle();
    }

    public final RectF a(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i6 = this.f5368f;
        if (i6 == -1 || (findViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    public final RectF b(ViewGroup viewGroup, RectF rectF) {
        View findViewById;
        int i6 = this.e;
        if (i6 == -1 || (findViewById = viewGroup.findViewById(i6)) == null) {
            return null;
        }
        rectF.set(findViewById.getLeft(), findViewById.getTop(), findViewById.getRight(), findViewById.getBottom());
        return rectF;
    }

    public final void c(boolean z5) {
        float[][] fArr = f5358E;
        float[][] fArr2 = f5359F;
        if (z5) {
            fArr2[4] = fArr2[3];
            fArr2[5] = fArr2[2];
            fArr[5] = fArr[2];
            fArr[6] = fArr[1];
        } else {
            fArr2[4] = fArr2[2];
            fArr2[5] = fArr2[3];
            fArr[5] = fArr[1];
            fArr[6] = fArr[2];
        }
        float[] fArr3 = fArr[this.f5364a];
        this.f5369h = fArr3[0];
        this.g = fArr3[1];
        int i6 = this.f5365b;
        if (i6 >= 6) {
            return;
        }
        float[] fArr4 = fArr2[i6];
        this.f5372k = fArr4[0];
        this.f5373l = fArr4[1];
    }

    public final String toString() {
        if (Float.isNaN(this.f5372k)) {
            return "rotation";
        }
        return this.f5372k + " , " + this.f5373l;
    }
}

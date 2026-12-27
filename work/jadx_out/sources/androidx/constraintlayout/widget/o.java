package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* loaded from: classes.dex */
public final class o {

    /* renamed from: o, reason: collision with root package name */
    public static final SparseIntArray f5799o;

    /* renamed from: a, reason: collision with root package name */
    public boolean f5800a;

    /* renamed from: b, reason: collision with root package name */
    public float f5801b;

    /* renamed from: c, reason: collision with root package name */
    public float f5802c;

    /* renamed from: d, reason: collision with root package name */
    public float f5803d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public float f5804f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f5805h;

    /* renamed from: i, reason: collision with root package name */
    public int f5806i;

    /* renamed from: j, reason: collision with root package name */
    public float f5807j;

    /* renamed from: k, reason: collision with root package name */
    public float f5808k;

    /* renamed from: l, reason: collision with root package name */
    public float f5809l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5810m;

    /* renamed from: n, reason: collision with root package name */
    public float f5811n;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f5799o = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(o oVar) {
        this.f5800a = oVar.f5800a;
        this.f5801b = oVar.f5801b;
        this.f5802c = oVar.f5802c;
        this.f5803d = oVar.f5803d;
        this.e = oVar.e;
        this.f5804f = oVar.f5804f;
        this.g = oVar.g;
        this.f5805h = oVar.f5805h;
        this.f5806i = oVar.f5806i;
        this.f5807j = oVar.f5807j;
        this.f5808k = oVar.f5808k;
        this.f5809l = oVar.f5809l;
        this.f5810m = oVar.f5810m;
        this.f5811n = oVar.f5811n;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f5837t);
        this.f5800a = true;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            switch (f5799o.get(index)) {
                case 1:
                    this.f5801b = obtainStyledAttributes.getFloat(index, this.f5801b);
                    break;
                case 2:
                    this.f5802c = obtainStyledAttributes.getFloat(index, this.f5802c);
                    break;
                case 3:
                    this.f5803d = obtainStyledAttributes.getFloat(index, this.f5803d);
                    break;
                case 4:
                    this.e = obtainStyledAttributes.getFloat(index, this.e);
                    break;
                case 5:
                    this.f5804f = obtainStyledAttributes.getFloat(index, this.f5804f);
                    break;
                case 6:
                    this.g = obtainStyledAttributes.getDimension(index, this.g);
                    break;
                case 7:
                    this.f5805h = obtainStyledAttributes.getDimension(index, this.f5805h);
                    break;
                case 8:
                    this.f5807j = obtainStyledAttributes.getDimension(index, this.f5807j);
                    break;
                case 9:
                    this.f5808k = obtainStyledAttributes.getDimension(index, this.f5808k);
                    break;
                case 10:
                    this.f5809l = obtainStyledAttributes.getDimension(index, this.f5809l);
                    break;
                case 11:
                    this.f5810m = true;
                    this.f5811n = obtainStyledAttributes.getDimension(index, this.f5811n);
                    break;
                case 12:
                    this.f5806i = p.n(obtainStyledAttributes, index, this.f5806i);
                    break;
            }
        }
        obtainStyledAttributes.recycle();
    }
}

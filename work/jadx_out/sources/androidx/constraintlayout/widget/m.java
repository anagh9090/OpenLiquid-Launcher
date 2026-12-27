package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import v.C2162e;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f5783n;

    /* renamed from: a, reason: collision with root package name */
    public boolean f5784a;

    /* renamed from: b, reason: collision with root package name */
    public int f5785b;

    /* renamed from: c, reason: collision with root package name */
    public int f5786c;

    /* renamed from: d, reason: collision with root package name */
    public String f5787d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f5788f;
    public float g;

    /* renamed from: h, reason: collision with root package name */
    public float f5789h;

    /* renamed from: i, reason: collision with root package name */
    public float f5790i;

    /* renamed from: j, reason: collision with root package name */
    public int f5791j;

    /* renamed from: k, reason: collision with root package name */
    public String f5792k;

    /* renamed from: l, reason: collision with root package name */
    public int f5793l;

    /* renamed from: m, reason: collision with root package name */
    public int f5794m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f5783n = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(m mVar) {
        this.f5784a = mVar.f5784a;
        this.f5785b = mVar.f5785b;
        this.f5787d = mVar.f5787d;
        this.e = mVar.e;
        this.f5788f = mVar.f5788f;
        this.f5789h = mVar.f5789h;
        this.g = mVar.g;
    }

    public final void b(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f5829l);
        this.f5784a = true;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            switch (f5783n.get(index)) {
                case 1:
                    this.f5789h = obtainStyledAttributes.getFloat(index, this.f5789h);
                    break;
                case 2:
                    this.e = obtainStyledAttributes.getInt(index, this.e);
                    break;
                case 3:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        this.f5787d = obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        this.f5787d = C2162e.f24313c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    this.f5788f = obtainStyledAttributes.getInt(index, 0);
                    break;
                case 5:
                    this.f5785b = p.n(obtainStyledAttributes, index, this.f5785b);
                    break;
                case 6:
                    this.f5786c = obtainStyledAttributes.getInteger(index, this.f5786c);
                    break;
                case 7:
                    this.g = obtainStyledAttributes.getFloat(index, this.g);
                    break;
                case 8:
                    this.f5791j = obtainStyledAttributes.getInteger(index, this.f5791j);
                    break;
                case 9:
                    this.f5790i = obtainStyledAttributes.getFloat(index, this.f5790i);
                    break;
                case 10:
                    int i7 = obtainStyledAttributes.peekValue(index).type;
                    if (i7 == 1) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                        this.f5794m = resourceId;
                        if (resourceId != -1) {
                            this.f5793l = -2;
                            break;
                        } else {
                            break;
                        }
                    } else if (i7 == 3) {
                        String string = obtainStyledAttributes.getString(index);
                        this.f5792k = string;
                        if (string.indexOf("/") > 0) {
                            this.f5794m = obtainStyledAttributes.getResourceId(index, -1);
                            this.f5793l = -2;
                            break;
                        } else {
                            this.f5793l = -1;
                            break;
                        }
                    } else {
                        this.f5793l = obtainStyledAttributes.getInteger(index, this.f5794m);
                        break;
                    }
            }
        }
        obtainStyledAttributes.recycle();
    }
}

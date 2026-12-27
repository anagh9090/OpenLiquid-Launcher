package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import java.util.HashMap;
import java.util.HashSet;
import v.C2162e;

/* loaded from: classes.dex */
public final class i extends AbstractC0178b {
    public int e = -1;

    /* renamed from: f, reason: collision with root package name */
    public String f5457f = null;
    public int g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f5458h = 0;

    /* renamed from: i, reason: collision with root package name */
    public float f5459i = Float.NaN;

    /* renamed from: j, reason: collision with root package name */
    public float f5460j = Float.NaN;

    /* renamed from: k, reason: collision with root package name */
    public float f5461k = Float.NaN;

    /* renamed from: l, reason: collision with root package name */
    public float f5462l = Float.NaN;

    /* renamed from: m, reason: collision with root package name */
    public int f5463m = 0;

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void a(HashMap hashMap) {
        throw null;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    /* renamed from: b */
    public final AbstractC0178b clone() {
        i iVar = new i();
        super.c(this);
        iVar.f5457f = this.f5457f;
        iVar.g = this.g;
        iVar.f5458h = this.f5458h;
        iVar.f5459i = this.f5459i;
        iVar.f5460j = Float.NaN;
        iVar.f5461k = this.f5461k;
        iVar.f5462l = this.f5462l;
        return iVar;
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void e(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.constraintlayout.widget.t.f5825h);
        SparseIntArray sparseIntArray = h.f5456a;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i6 = 0; i6 < indexCount; i6++) {
            int index = obtainStyledAttributes.getIndex(i6);
            SparseIntArray sparseIntArray2 = h.f5456a;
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
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        this.f5457f = obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        this.f5457f = C2162e.f24313c[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    }
                case 4:
                    this.e = obtainStyledAttributes.getInteger(index, this.e);
                    break;
                case 5:
                    this.f5458h = obtainStyledAttributes.getInt(index, this.f5458h);
                    break;
                case 6:
                    this.f5461k = obtainStyledAttributes.getFloat(index, this.f5461k);
                    break;
                case 7:
                    this.f5462l = obtainStyledAttributes.getFloat(index, this.f5462l);
                    break;
                case 8:
                    float f6 = obtainStyledAttributes.getFloat(index, this.f5460j);
                    this.f5459i = f6;
                    this.f5460j = f6;
                    break;
                case 9:
                    this.f5463m = obtainStyledAttributes.getInt(index, this.f5463m);
                    break;
                case 10:
                    this.g = obtainStyledAttributes.getInt(index, this.g);
                    break;
                case 11:
                    this.f5459i = obtainStyledAttributes.getFloat(index, this.f5459i);
                    break;
                case 12:
                    this.f5460j = obtainStyledAttributes.getFloat(index, this.f5460j);
                    break;
                default:
                    Integer.toHexString(index);
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }

    @Override // androidx.constraintlayout.motion.widget.AbstractC0178b
    public final void d(HashSet hashSet) {
    }
}

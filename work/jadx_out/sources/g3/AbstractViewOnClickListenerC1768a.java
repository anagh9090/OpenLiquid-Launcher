package g3;

import P.g;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.T1;
import java.util.ArrayList;

/* renamed from: g3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractViewOnClickListenerC1768a extends V.b implements View.OnClickListener {

    /* renamed from: E, reason: collision with root package name */
    public static final int[] f21506E = new int[2];

    /* renamed from: A, reason: collision with root package name */
    public final CellLayout f21507A;

    /* renamed from: B, reason: collision with root package name */
    public final Context f21508B;

    /* renamed from: C, reason: collision with root package name */
    public final C1771d f21509C;

    /* renamed from: D, reason: collision with root package name */
    public final Rect f21510D;

    public AbstractViewOnClickListenerC1768a(CellLayout cellLayout) {
        super(cellLayout);
        this.f21510D = new Rect();
        this.f21507A = cellLayout;
        this.f21508B = cellLayout.getContext();
        this.f21509C = T1.b().f17369f;
    }

    @Override // V.b
    public final boolean A(int i6, int i7) {
        if (i7 == 16 && i6 != Integer.MIN_VALUE) {
            String H5 = H(i6);
            this.f21509C.c(this.f21507A, I(i6), H5);
            return true;
        }
        return false;
    }

    @Override // V.b
    public final void B(int i6, AccessibilityEvent accessibilityEvent) {
        if (i6 != Integer.MIN_VALUE) {
            accessibilityEvent.setContentDescription(this.f21508B.getString(R.string.action_move_here));
            return;
        }
        throw new IllegalArgumentException("Invalid virtual view id");
    }

    @Override // V.b
    public final void D(int i6, g gVar) {
        if (i6 != Integer.MIN_VALUE) {
            gVar.k(J(i6));
            Rect I5 = I(i6);
            AccessibilityNodeInfo accessibilityNodeInfo = gVar.f2382a;
            accessibilityNodeInfo.setBoundsInParent(I5);
            gVar.a(16);
            accessibilityNodeInfo.setClickable(true);
            accessibilityNodeInfo.setFocusable(true);
            return;
        }
        throw new IllegalArgumentException("Invalid virtual view id");
    }

    public abstract String H(int i6);

    public final Rect I(int i6) {
        CellLayout cellLayout = this.f21507A;
        int countX = i6 % cellLayout.getCountX();
        int countX2 = i6 / cellLayout.getCountX();
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) this.f21509C.f21515m.f1219c;
        this.f21507A.g(countX, countX2, abstractC1584i1.f18363q, abstractC1584i1.f18364r, this.f21510D);
        return this.f21510D;
    }

    public abstract String J(int i6);

    public abstract int K(int i6);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        A(this.f3606u, 16);
    }

    @Override // V.b
    public final int w(float f6, float f7) {
        if (f6 >= 0.0f && f7 >= 0.0f) {
            CellLayout cellLayout = this.f21507A;
            if (f6 <= cellLayout.getMeasuredWidth() && f7 <= cellLayout.getMeasuredHeight()) {
                int[] iArr = f21506E;
                cellLayout.C((int) f6, (int) f7, iArr);
                return K((cellLayout.getCountX() * iArr[1]) + iArr[0]);
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override // V.b
    public final void x(ArrayList arrayList) {
        CellLayout cellLayout = this.f21507A;
        int countY = cellLayout.getCountY() * cellLayout.getCountX();
        for (int i6 = 0; i6 < countY; i6++) {
            if (K(i6) == i6) {
                arrayList.add(Integer.valueOf(i6));
            }
        }
    }
}

package com.google.android.material.transformation;

import B.c;
import G2.a;
import O.S;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.WeakHashMap;

@Deprecated
/* loaded from: classes.dex */
public abstract class ExpandableBehavior extends c {

    /* renamed from: a, reason: collision with root package name */
    public int f16465a = 0;

    public ExpandableBehavior() {
    }

    @Override // B.c
    public abstract boolean b(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B.c
    public final boolean d(View view, View view2) {
        Object obj = (a) view2;
        boolean z5 = ((FloatingActionButton) obj).f16259y.f1278k;
        int i6 = 2;
        if (z5) {
            int i7 = this.f16465a;
            if (i7 != 0 && i7 != 2) {
                return false;
            }
        } else if (this.f16465a != 1) {
            return false;
        }
        if (z5) {
            i6 = 1;
        }
        this.f16465a = i6;
        s((View) obj, view, z5, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // B.c
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i6) {
        a aVar;
        boolean z5;
        int i7;
        int i8 = 1;
        WeakHashMap weakHashMap = S.f2213a;
        if (!view.isLaidOut()) {
            ArrayList d6 = coordinatorLayout.d(view);
            int size = d6.size();
            int i9 = 0;
            while (true) {
                if (i9 < size) {
                    View view2 = (View) d6.get(i9);
                    if (b(view, view2)) {
                        aVar = (a) view2;
                        break;
                    }
                    i9++;
                } else {
                    aVar = null;
                    break;
                }
            }
            if (aVar != null && (!(z5 = ((FloatingActionButton) aVar).f16259y.f1278k) ? this.f16465a == 1 : !((i7 = this.f16465a) != 0 && i7 != 2))) {
                if (!z5) {
                    i8 = 2;
                }
                this.f16465a = i8;
                view.getViewTreeObserver().addOnPreDrawListener(new V2.a(this, view, i8, aVar));
            }
        }
        return false;
    }

    public abstract void s(View view, View view2, boolean z5, boolean z6);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}

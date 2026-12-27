package com.google.android.material.transformation;

import B.f;
import O.S;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.bumptech.glide.manager.d;
import com.google.android.renderscript.R;
import java.util.HashMap;
import java.util.WeakHashMap;
import m2.h;
import t2.C2129c;

@Deprecated
/* loaded from: classes.dex */
public class FabTransformationSheetBehavior extends FabTransformationBehavior {

    /* renamed from: i, reason: collision with root package name */
    public HashMap f16473i;

    public FabTransformationSheetBehavior() {
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior, com.google.android.material.transformation.ExpandableBehavior
    public final void s(View view, View view2, boolean z5, boolean z6) {
        boolean z7;
        ViewParent parent = view2.getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z5) {
                this.f16473i = new HashMap(childCount);
            }
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = coordinatorLayout.getChildAt(i6);
                if ((childAt.getLayoutParams() instanceof f) && (((f) childAt.getLayoutParams()).f175a instanceof FabTransformationScrimBehavior)) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (childAt != view2 && !z7) {
                    if (!z5) {
                        HashMap hashMap = this.f16473i;
                        if (hashMap != null && hashMap.containsKey(childAt)) {
                            int intValue = ((Integer) this.f16473i.get(childAt)).intValue();
                            WeakHashMap weakHashMap = S.f2213a;
                            childAt.setImportantForAccessibility(intValue);
                        }
                    } else {
                        this.f16473i.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        WeakHashMap weakHashMap2 = S.f2213a;
                        childAt.setImportantForAccessibility(4);
                    }
                }
            }
            if (!z5) {
                this.f16473i = null;
            }
        }
        super.s(view, view2, z5, z6);
    }

    @Override // com.google.android.material.transformation.FabTransformationBehavior
    public final h z(Context context, boolean z5) {
        int i6;
        if (z5) {
            i6 = R.animator.mtrl_fab_transformation_sheet_expand_spec;
        } else {
            i6 = R.animator.mtrl_fab_transformation_sheet_collapse_spec;
        }
        h hVar = new h(11, false);
        hVar.f22687l = C2129c.b(context, i6);
        hVar.f22688m = new d(22);
        return hVar;
    }

    public FabTransformationSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}

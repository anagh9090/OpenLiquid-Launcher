package B2;

import I2.C0057a;
import O.S;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.HashMap;
import java.util.HashSet;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class j implements ViewGroup.OnHierarchyChangeListener {

    /* renamed from: k, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f532k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ChipGroup f533l;

    public j(ChipGroup chipGroup) {
        this.f533l = chipGroup;
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewAdded(View view, View view2) {
        ChipGroup chipGroup = this.f533l;
        if (view == chipGroup && (view2 instanceof Chip)) {
            if (view2.getId() == -1) {
                WeakHashMap weakHashMap = S.f2213a;
                view2.setId(View.generateViewId());
            }
            Chip chip = (Chip) view2;
            C0057a c0057a = chipGroup.f16158r;
            ((HashMap) c0057a.f1559m).put(Integer.valueOf(chip.getId()), chip);
            if (chip.isChecked()) {
                c0057a.a(chip);
            }
            chip.setInternalOnCheckedChangeListener(new f5.h(6, c0057a));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f532k;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public final void onChildViewRemoved(View view, View view2) {
        ChipGroup chipGroup = this.f533l;
        if (view == chipGroup && (view2 instanceof Chip)) {
            Chip chip = (Chip) view2;
            C0057a c0057a = chipGroup.f16158r;
            c0057a.getClass();
            chip.setInternalOnCheckedChangeListener(null);
            ((HashMap) c0057a.f1559m).remove(Integer.valueOf(chip.getId()));
            ((HashSet) c0057a.f1560n).remove(Integer.valueOf(chip.getId()));
        }
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.f532k;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}

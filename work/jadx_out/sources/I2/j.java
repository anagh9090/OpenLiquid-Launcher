package I2;

import android.view.View;
import com.google.android.material.internal.NavigationMenuItemView;

/* loaded from: classes.dex */
public final class j implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ t f1625k;

    public j(t tVar) {
        this.f1625k = tVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
        t tVar = this.f1625k;
        l lVar = tVar.f1650o;
        boolean z5 = true;
        if (lVar != null) {
            lVar.f1628p = true;
        }
        l.m itemData = navigationMenuItemView.getItemData();
        boolean q5 = tVar.f1648m.q(itemData, tVar, 0);
        if (itemData != null && itemData.isCheckable() && q5) {
            tVar.f1650o.t(itemData);
        } else {
            z5 = false;
        }
        l lVar2 = tVar.f1650o;
        if (lVar2 != null) {
            lVar2.f1628p = false;
        }
        if (z5) {
            tVar.d();
        }
    }
}

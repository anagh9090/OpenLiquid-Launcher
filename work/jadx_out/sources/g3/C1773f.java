package g3;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.google.android.renderscript.R;
import com.luutinhit.launcher6.AbstractC1584i1;
import com.luutinhit.launcher6.C1558c;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.P0;
import com.luutinhit.launcher6.W2;
import java.util.ArrayList;

/* renamed from: g3.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1773f extends AbstractViewOnClickListenerC1768a {
    public static String L(Context context, View view) {
        AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) view.getTag();
        if (abstractC1584i1 instanceof W2) {
            return context.getString(R.string.create_folder_with, abstractC1584i1.f18371y);
        }
        if (abstractC1584i1 instanceof P0) {
            if (TextUtils.isEmpty(abstractC1584i1.f18371y)) {
                ArrayList arrayList = ((P0) abstractC1584i1).f17265B;
                int size = arrayList.size();
                W2 w22 = null;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    W2 w23 = (W2) obj;
                    if (w22 == null || w22.f18367u > w23.f18367u) {
                        w22 = w23;
                    }
                }
                if (w22 != null) {
                    return context.getString(R.string.add_to_folder_with_app, w22.f18371y);
                }
            }
            return context.getString(R.string.add_to_folder, abstractC1584i1.f18371y);
        }
        return "";
    }

    @Override // g3.AbstractViewOnClickListenerC1768a
    public final String H(int i6) {
        CellLayout cellLayout = this.f21507A;
        int countX = i6 % cellLayout.getCountX();
        int countX2 = i6 / cellLayout.getCountX();
        G.d dVar = this.f21509C.f21515m;
        View e = cellLayout.f16637M.e(countX, countX2);
        Context context = this.f21508B;
        if (e != null && e != ((View) dVar.f1220d)) {
            AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) e.getTag();
            if (!(abstractC1584i1 instanceof C1558c) && !(abstractC1584i1 instanceof W2)) {
                if (abstractC1584i1 instanceof P0) {
                    return context.getString(R.string.added_to_folder);
                }
                return "";
            }
            return context.getString(R.string.folder_created);
        }
        return context.getString(R.string.item_moved);
    }

    @Override // g3.AbstractViewOnClickListenerC1768a
    public final String J(int i6) {
        CellLayout cellLayout = this.f21507A;
        int countX = i6 % cellLayout.getCountX();
        int countX2 = i6 / cellLayout.getCountX();
        G.d dVar = this.f21509C.f21515m;
        View e = cellLayout.f16637M.e(countX, countX2);
        Context context = this.f21508B;
        if (e != null && e != ((View) dVar.f1220d)) {
            return L(context, e);
        }
        if (cellLayout.f16638N) {
            return context.getString(R.string.move_to_hotseat_position, String.valueOf(i6 + 1));
        }
        return context.getString(R.string.move_to_empty_cell, String.valueOf(countX2 + 1), String.valueOf(countX + 1));
    }

    @Override // g3.AbstractViewOnClickListenerC1768a
    public final int K(int i6) {
        CellLayout cellLayout = this.f21507A;
        int countX = cellLayout.getCountX();
        int countY = cellLayout.getCountY();
        int i7 = i6 % countX;
        int i8 = i6 / countX;
        G.d dVar = this.f21509C.f21515m;
        int i9 = dVar.f1218b;
        if (i9 != 3 || !cellLayout.f16638N) {
            if (i9 == 3) {
                AbstractC1584i1 abstractC1584i1 = (AbstractC1584i1) dVar.f1219c;
                int i10 = abstractC1584i1.f18363q;
                int i11 = abstractC1584i1.f18364r;
                for (int i12 = 0; i12 < i10; i12++) {
                    for (int i13 = 0; i13 < i11; i13++) {
                        int i14 = i7 - i12;
                        int i15 = i8 - i13;
                        if (i14 >= 0 && i15 >= 0) {
                            boolean z5 = true;
                            for (int i16 = i14; i16 < i14 + i10 && z5; i16++) {
                                for (int i17 = i15; i17 < i15 + i11; i17++) {
                                    if (i16 < countX && i17 < countY) {
                                        if (i16 < cellLayout.f16657p && i17 < cellLayout.f16658q) {
                                            if (!cellLayout.f16664w[i16][i17]) {
                                            }
                                        } else {
                                            throw new RuntimeException("Position exceeds the bound of this CellLayout");
                                        }
                                    }
                                    z5 = false;
                                }
                            }
                            if (z5) {
                                return (countX * i15) + i14;
                            }
                        }
                    }
                }
                return -1;
            }
            View e = cellLayout.f16637M.e(i7, i8);
            if (e != null && e != ((View) dVar.f1220d)) {
                if (dVar.f1218b != 2) {
                    AbstractC1584i1 abstractC1584i12 = (AbstractC1584i1) e.getTag();
                    if (!(abstractC1584i12 instanceof C1558c) && !(abstractC1584i12 instanceof P0) && !(abstractC1584i12 instanceof W2)) {
                        return -1;
                    }
                } else {
                    return -1;
                }
            }
            return i6;
        }
        return -1;
    }
}

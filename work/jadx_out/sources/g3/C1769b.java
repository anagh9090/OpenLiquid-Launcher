package g3;

import com.google.android.renderscript.R;
import com.luutinhit.launcher6.CellLayout;
import com.luutinhit.launcher6.FolderPagedView;

/* renamed from: g3.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1769b extends AbstractViewOnClickListenerC1768a {

    /* renamed from: F, reason: collision with root package name */
    public final int f21511F;

    /* renamed from: G, reason: collision with root package name */
    public final FolderPagedView f21512G;

    public C1769b(CellLayout cellLayout) {
        super(cellLayout);
        FolderPagedView folderPagedView = (FolderPagedView) cellLayout.getParent();
        this.f21512G = folderPagedView;
        this.f21511F = cellLayout.getCountY() * cellLayout.getCountX() * folderPagedView.indexOfChild(cellLayout);
    }

    @Override // g3.AbstractViewOnClickListenerC1768a
    public final String H(int i6) {
        return this.f21508B.getString(R.string.item_moved);
    }

    @Override // g3.AbstractViewOnClickListenerC1768a
    public final String J(int i6) {
        return this.f21508B.getString(R.string.move_to_position, Integer.valueOf(i6 + this.f21511F + 1));
    }

    @Override // g3.AbstractViewOnClickListenerC1768a
    public final int K(int i6) {
        return Math.min(i6, (this.f21512G.getAllocatedContentSize() - this.f21511F) - 1);
    }
}

package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class a implements View.OnClickListener {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ SearchView f5292k;

    public a(SearchView searchView) {
        this.f5292k = searchView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String flattenToShortString;
        SearchView searchView = this.f5292k;
        ImageView imageView = searchView.f5163D;
        SearchView.SearchAutoComplete searchAutoComplete = searchView.f5198z;
        if (view == imageView) {
            searchView.y(false);
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
            View.OnClickListener onClickListener = searchView.f5181V;
            if (onClickListener != null) {
                onClickListener.onClick(searchView);
                return;
            }
            return;
        }
        if (view == searchView.f5165F) {
            searchView.o();
            return;
        }
        if (view == searchView.f5164E) {
            searchView.s();
            return;
        }
        if (view == searchView.f5166G) {
            SearchableInfo searchableInfo = searchView.f5193l0;
            if (searchableInfo != null) {
                try {
                    if (searchableInfo.getVoiceSearchLaunchWebSearch()) {
                        Intent intent = new Intent(searchView.f5177R);
                        ComponentName searchActivity = searchableInfo.getSearchActivity();
                        if (searchActivity == null) {
                            flattenToShortString = null;
                        } else {
                            flattenToShortString = searchActivity.flattenToShortString();
                        }
                        intent.putExtra("calling_package", flattenToShortString);
                        searchView.getContext().startActivity(intent);
                        return;
                    }
                    if (searchableInfo.getVoiceSearchLaunchRecognizer()) {
                        searchView.getContext().startActivity(searchView.m(searchView.f5178S, searchableInfo));
                        return;
                    }
                    return;
                } catch (ActivityNotFoundException unused) {
                    return;
                }
            }
        }
        if (view == searchAutoComplete) {
            searchView.n();
        }
    }
}

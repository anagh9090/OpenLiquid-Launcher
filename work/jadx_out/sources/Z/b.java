package Z;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import java.nio.ByteBuffer;
import m3.C1956d;

/* loaded from: classes.dex */
public final class b extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final EditText f4152a;

    /* renamed from: b, reason: collision with root package name */
    public final P2.e f4153b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        int i6;
        P2.e eVar = new P2.e(14);
        this.f4152a = editText;
        this.f4153b = eVar;
        if (androidx.emoji2.text.h.f5959j != null) {
            androidx.emoji2.text.h a6 = androidx.emoji2.text.h.a();
            if (a6.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            V1.i iVar = a6.e;
            iVar.getClass();
            Bundle bundle = editorInfo.extras;
            Y.b bVar = (Y.b) ((C1956d) iVar.f3708c).f22832l;
            int a7 = bVar.a(4);
            if (a7 != 0) {
                i6 = ((ByteBuffer) bVar.f2205n).getInt(a7 + bVar.f2202k);
            } else {
                i6 = 0;
            }
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", i6);
            Bundle bundle2 = editorInfo.extras;
            ((androidx.emoji2.text.h) iVar.f3706a).getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i6, int i7) {
        Editable editableText = this.f4152a.getEditableText();
        this.f4153b.getClass();
        if (!P2.e.k(this, editableText, i6, i7, false) && !super.deleteSurroundingText(i6, i7)) {
            return false;
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i6, int i7) {
        Editable editableText = this.f4152a.getEditableText();
        this.f4153b.getClass();
        if (P2.e.k(this, editableText, i6, i7, true) || super.deleteSurroundingTextInCodePoints(i6, i7)) {
            return true;
        }
        return false;
    }
}

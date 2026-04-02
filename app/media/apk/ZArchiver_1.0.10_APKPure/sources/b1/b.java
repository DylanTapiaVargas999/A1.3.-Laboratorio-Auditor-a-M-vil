package b1;

import android.text.Editable;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.SurroundingText;
import ru.zdevs.zarchiver.ui.editor.EditableView;
/* loaded from: classes.dex */
public final class b extends BaseInputConnection {

    /* renamed from: a  reason: collision with root package name */
    public final ru.zdevs.zarchiver.ui.editor.b f201a;

    /* renamed from: b  reason: collision with root package name */
    public final EditableView f202b;

    /* renamed from: c  reason: collision with root package name */
    public int f203c;

    public b(EditableView editableView, ru.zdevs.zarchiver.ui.editor.b bVar) {
        super(editableView, true);
        this.f201a = bVar;
        this.f202b = editableView;
        this.f203c = 0;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        synchronized (this) {
            int i2 = this.f203c;
            if (i2 < 0) {
                return false;
            }
            ru.zdevs.zarchiver.ui.editor.b bVar = this.f201a;
            bVar.f1704e = true;
            bVar.f1705f = 0;
            this.f203c = i2 + 1;
            return true;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i2) {
        EditableView editableView = this.f202b;
        try {
            editableView.getKeyListener().clearMetaKeyState(editableView, this.f201a, i2);
            return true;
        } catch (AbstractMethodError unused) {
            return true;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        synchronized (this) {
            boolean z2 = false;
            if (this.f203c <= 0) {
                return false;
            }
            ru.zdevs.zarchiver.ui.editor.b bVar = this.f201a;
            bVar.f1704e = false;
            int i2 = bVar.f1705f;
            if (i2 != 0) {
                ((EditableView) bVar.f1700a).m(i2);
                bVar.f1705f = 0;
            }
            int i3 = this.f203c - 1;
            this.f203c = i3;
            if (i3 > 0) {
                z2 = true;
            }
            return z2;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public final Editable getEditable() {
        return this.f201a;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i2) {
        return super.getSelectedText(i2 | 1);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final SurroundingText getSurroundingText(int i2, int i3, int i4) {
        return super.getSurroundingText(i2, i3, i4 | 1);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i2, int i3) {
        if (i2 < 0) {
            return null;
        }
        return this.f201a.i(i2);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i2, int i3) {
        if (i2 < 0) {
            return null;
        }
        return this.f201a.i(-i2);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i2) {
        return this.f202b.n(i2);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z2) {
        return !z2;
    }
}

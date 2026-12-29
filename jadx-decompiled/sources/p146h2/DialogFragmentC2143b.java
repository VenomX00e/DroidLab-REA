package p146h2;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.os.Bundle;
import p160k2.AbstractC2433r;

/* JADX INFO: renamed from: h2.b */
/* JADX INFO: loaded from: classes.dex */
public class DialogFragmentC2143b extends DialogFragment {

    /* JADX INFO: renamed from: i */
    public Dialog f7405i;

    /* JADX INFO: renamed from: j */
    public DialogInterface.OnCancelListener f7406j;

    /* JADX INFO: renamed from: k */
    public AlertDialog f7407k;

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnCancelListener onCancelListener = this.f7406j;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    @Override // android.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = this.f7405i;
        if (dialog != null) {
            return dialog;
        }
        setShowsDialog(false);
        if (this.f7407k == null) {
            Activity activity = getActivity();
            AbstractC2433r.m4773b(activity);
            this.f7407k = new AlertDialog.Builder(activity).create();
        }
        return this.f7407k;
    }
}

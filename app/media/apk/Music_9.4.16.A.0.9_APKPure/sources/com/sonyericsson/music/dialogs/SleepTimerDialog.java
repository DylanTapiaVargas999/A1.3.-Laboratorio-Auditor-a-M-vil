package com.sonyericsson.music.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.ActivityProcessPreferenceUtils;
import com.sonyericsson.music.common.MusicUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class SleepTimerDialog extends DialogFragment {
    private static final String KEY_SELECTED_OPTION = "key_selected_option";
    private static final int NBR_OF_MILLISECONDS_PER_MINUTE = 60000;
    public static final String TAG = "sleeptimer_dialog";
    private static final Map<SleepTimerOption, Integer> sButtonsMap;
    RadioGroup mRadioGroup;
    SleepTimerOption mSelectedOption = null;
    SleepTimerController mSleepTimerController;

    /* loaded from: classes.dex */
    public interface SleepTimerController {
        void activateDelayedPause(long j);

        long getDelayedPausedEndMillis();
    }

    /* loaded from: classes.dex */
    public enum SleepTimerOption {
        OFF(R.string.sleep_timer_disabled, -1, -1),
        FIFTEEN_MINUTES(R.string.sleep_timer_minutes, 15, 900000),
        THIRTY_MINUTES(R.string.sleep_timer_minutes, 30, 1800000),
        ONE_HOUR(R.string.sleep_timer_one_hour, -1, 3600000),
        TWO_HOURS(R.string.sleep_timer_hours, 2, 7200000),
        TWO_MINUTES(R.string.sleep_timer_minutes, 2, 120000);
        
        private final int mRadioButtonTextArg;
        private final int mRadioButtonTextResId;
        private final long mSharedPrefsValue;

        SleepTimerOption(int i, int i2, long j) {
            this.mRadioButtonTextResId = i;
            this.mRadioButtonTextArg = i2;
            this.mSharedPrefsValue = j;
        }

        public static SleepTimerOption translateMillisToOption(long j) {
            SleepTimerOption sleepTimerOption = OFF;
            if (j == sleepTimerOption.getSharedPrefsValue()) {
                return sleepTimerOption;
            }
            SleepTimerOption sleepTimerOption2 = FIFTEEN_MINUTES;
            if (j == sleepTimerOption2.getSharedPrefsValue()) {
                return sleepTimerOption2;
            }
            SleepTimerOption sleepTimerOption3 = THIRTY_MINUTES;
            if (j == sleepTimerOption3.getSharedPrefsValue()) {
                return sleepTimerOption3;
            }
            SleepTimerOption sleepTimerOption4 = ONE_HOUR;
            if (j == sleepTimerOption4.getSharedPrefsValue()) {
                return sleepTimerOption4;
            }
            SleepTimerOption sleepTimerOption5 = TWO_HOURS;
            if (j == sleepTimerOption5.getSharedPrefsValue()) {
                return sleepTimerOption5;
            }
            SleepTimerOption sleepTimerOption6 = TWO_MINUTES;
            return j == sleepTimerOption6.getSharedPrefsValue() ? sleepTimerOption6 : sleepTimerOption;
        }

        public String getRadioButtonText(Context context) {
            int i = this.mRadioButtonTextArg;
            return i != -1 ? context.getString(this.mRadioButtonTextResId, Integer.valueOf(i)) : context.getString(this.mRadioButtonTextResId);
        }

        public long getSharedPrefsValue() {
            return this.mSharedPrefsValue;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        sButtonsMap = hashMap;
        hashMap.put(SleepTimerOption.OFF, Integer.valueOf(R.id.option0));
        hashMap.put(SleepTimerOption.FIFTEEN_MINUTES, Integer.valueOf(R.id.option1));
        hashMap.put(SleepTimerOption.THIRTY_MINUTES, Integer.valueOf(R.id.option2));
        hashMap.put(SleepTimerOption.ONE_HOUR, Integer.valueOf(R.id.option3));
        hashMap.put(MusicUtils.isDebugBuild() ? SleepTimerOption.TWO_MINUTES : SleepTimerOption.TWO_HOURS, Integer.valueOf(R.id.option4));
    }

    private int getRadioButtonId(SleepTimerOption sleepTimerOption) {
        Integer num = sButtonsMap.get(sleepTimerOption);
        return num != null ? num.intValue() : R.id.option0;
    }

    private void initRadioButtons(RadioGroup radioGroup, Context context) {
        if (context != null) {
            for (Map.Entry<SleepTimerOption, Integer> entry : sButtonsMap.entrySet()) {
                ((RadioButton) radioGroup.findViewById(entry.getValue().intValue())).setText(entry.getKey().getRadioButtonText(context));
            }
        }
    }

    public static SleepTimerDialog newInstance() {
        return new SleepTimerDialog();
    }

    void checkButtonWithSavedOption(Context context, long j) {
        if (context == null || this.mRadioGroup == null) {
            return;
        }
        SleepTimerOption sleepTimerOption = this.mSelectedOption;
        if (sleepTimerOption == null) {
            sleepTimerOption = SleepTimerOption.translateMillisToOption(ActivityProcessPreferenceUtils.getSleepTimerValue(context));
            if (j == -1) {
                sleepTimerOption = SleepTimerOption.OFF;
                ActivityProcessPreferenceUtils.setSleepTimerValue(context, sleepTimerOption.getSharedPrefsValue());
            }
        }
        this.mRadioGroup.check(getRadioButtonId(sleepTimerOption));
    }

    SleepTimerOption getOption(int i) {
        for (Map.Entry<SleepTimerOption, Integer> entry : sButtonsMap.entrySet()) {
            if (entry.getValue().intValue() == i) {
                return entry.getKey();
            }
        }
        return SleepTimerOption.OFF;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final FragmentActivity activity = getActivity();
        if (bundle != null) {
            this.mSelectedOption = (SleepTimerOption) bundle.getSerializable(KEY_SELECTED_OPTION);
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = LayoutInflater.from(activity).inflate(R.layout.sleep_timer_dialog, (ViewGroup) null);
        builder.setView(inflate);
        builder.setTitle(R.string.menu_sleep_timer);
        RadioGroup radioGroup = (RadioGroup) inflate.findViewById(R.id.time_interval);
        this.mRadioGroup = radioGroup;
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.sonyericsson.music.dialogs.SleepTimerDialog.1
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup2, int i) {
                SleepTimerDialog sleepTimerDialog = SleepTimerDialog.this;
                sleepTimerDialog.mSelectedOption = sleepTimerDialog.getOption(i);
            }
        });
        initRadioButtons(this.mRadioGroup, activity);
        SleepTimerController sleepTimerController = this.mSleepTimerController;
        if (sleepTimerController != null) {
            checkButtonWithSavedOption(activity, sleepTimerController.getDelayedPausedEndMillis());
        }
        builder.setPositiveButton(R.string.gui_ok_txt, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.dialogs.SleepTimerDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                SleepTimerController sleepTimerController2;
                SleepTimerDialog sleepTimerDialog = SleepTimerDialog.this;
                SleepTimerOption sleepTimerOption = sleepTimerDialog.mSelectedOption;
                if (sleepTimerOption == null || (sleepTimerController2 = sleepTimerDialog.mSleepTimerController) == null) {
                    dialogInterface.dismiss();
                    return;
                }
                sleepTimerController2.activateDelayedPause(sleepTimerOption.getSharedPrefsValue());
                ActivityProcessPreferenceUtils.setSleepTimerValue(activity, SleepTimerDialog.this.mSelectedOption.getSharedPrefsValue());
                dialogInterface.dismiss();
            }
        });
        builder.setNegativeButton(R.string.gui_cancel_txt, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.dialogs.SleepTimerDialog.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.setCancelable(true);
        return builder.create();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(KEY_SELECTED_OPTION, this.mSelectedOption);
    }

    public void setSleepTimerController(SleepTimerController sleepTimerController) {
        this.mSleepTimerController = sleepTimerController;
        if (sleepTimerController != null) {
            checkButtonWithSavedOption(getActivity(), this.mSleepTimerController.getDelayedPausedEndMillis());
        }
    }
}

package ir.shariaty.myjava.model;
import com.google.gson.annotations.SerializedName;
public class ProfileModels {
    public static class ProfileApiResponse {

        @SerializedName("result")
        private Result result;

        @SerializedName("success")
        private boolean success;

        public Result getResult() { return result; }
        public boolean isSuccess() { return success; }

        public static class Result {

            @SerializedName("name")
            private String name;

            @SerializedName("surname")
            private String surname;

            @SerializedName("userName")
            private String userName;

            @SerializedName("emailAddress")
            private String emailAddress;

            @SerializedName("phoneNumber")
            private String phoneNumber;

            @SerializedName("isPhoneNumberConfirmed")
            private boolean isPhoneNumberConfirmed;

            @SerializedName("timezone")
            private String timezone;

            @SerializedName("qrCodeSetupImageUrl")
            private String qrCodeSetupImageUrl;

            @SerializedName("isGoogleAuthenticatorEnabled")
            private boolean isGoogleAuthenticatorEnabled;

            public String getName() { return name; }
            public String getSurname() { return surname; }
            public String getUserName() { return userName; }
            public String getEmailAddress() { return emailAddress; }
            public String getPhoneNumber() { return phoneNumber; }
            public boolean isPhoneNumberConfirmed() { return isPhoneNumberConfirmed; }
            public String getTimezone() { return timezone; }
            public String getQrCodeSetupImageUrl() { return qrCodeSetupImageUrl; }
            public boolean isGoogleAuthenticatorEnabled() { return isGoogleAuthenticatorEnabled; }
        }
    }

    public static class ProfilePictureApiResponse {

        @SerializedName("result")
        private Result result;

        @SerializedName("success")
        private boolean success;

        public Result getResult() { return result; }
        public boolean isSuccess() { return success; }

        public static class Result {

            @SerializedName("profilePicture")
            private String profilePicture;

            public String getProfilePicture() { return profilePicture; }
        }
    }
}

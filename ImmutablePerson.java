public final class ImmutablePerson {
    private final String name;
    private final int age;
    private final MutableHobbies hobbies;

    public ImmutablePerson(String name, int age, MutableHobbies hobbies) {
        this.name = name;
        this.age = age;
        if (hobbies != null) {
            this.hobbies = new MutableHobbies(hobbies.getDetail());
        } else {
            this.hobbies = null;
        }
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public MutableHobbies getHobbies() {
        if (hobbies != null) {
            return new MutableHobbies(hobbies.getDetail());
        }
        return null;
    }
}

class MutableHobbies {
    private String detail;

    public MutableHobbies(String detail) {
        this.detail = detail;
    }

    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }
}
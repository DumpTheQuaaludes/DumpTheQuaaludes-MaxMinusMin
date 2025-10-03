
import java.util.List;

public class MaxMinusMin {
    /**
     * Return the difference between the highest and lowest values of the List.
     * This will require you to know some of the List interface methods.
     *
     * @param nums an List<Integer> containing varying nums.
     * @return the max value of nums minus the min value of nums.
     */
    public int difference(List<Integer> nums){
        Integer lowest_value = Integer.MAX_VALUE;
        Integer highest_value = Integer.MIN_VALUE;

        for(int i : nums)
        {
            if(i < lowest_value)
            {
                lowest_value = i;
            }

            if(i > highest_value)
            {
                highest_value = i;
            }
        }

        return (highest_value - lowest_value);
    }
}

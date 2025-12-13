#include <iostream>
#include <fstream>
#include <sstream>
#include <string>
#include <vector>
#include <tuple>
#include <algorithm>
#include <iterator>

#define RED_TEXT "\e[31m"
#define GREEN_TEXT "\e[32m"
#define PLAIN_TEXT "\e[0m"

using namespace std;

template <typename T>
bool test(const char* testName, T v1, T v2)
{
    if (v1 == v2) {
        cout << PLAIN_TEXT << testName << GREEN_TEXT << " PASSED" << PLAIN_TEXT << endl;
        return true;
    }
    cout << PLAIN_TEXT << testName << RED_TEXT << " FAILED!" << PLAIN_TEXT << " Got " << v1 << " expected " << v2 << endl;
    return false;
}

long add(long a, long b) { return a == -1 ? b : a+b; }
long multiply(long a, long b) { return a == -1 ? b : a*b; }

long grandSum(const char* fileName)
{
    std::ifstream infile(fileName);

    std::string line;
    std::vector<vector<long>>* nums = new std::vector<vector<long>>;
    std::vector<long(*)(long, long)>* ops = new std::vector<long(*)(long,long)>();
    long grandSum = 0;

    long (*addPtr)(long, long) = add;
    long (*multPtr)(long, long) = multiply;

    while (std::getline(infile, line))
    {
        if (line.find('+') == std::string::npos)
        {
            istringstream is(line);
            nums->push_back(std::vector<long>(istream_iterator<long>(is), istream_iterator<long>()));
        }
        else
        {
            for (char c : line)
            {
                if (c == ' ') continue;
                if (c == '+') ops->push_back(addPtr);
                if (c == '*') ops->push_back(multPtr);
            }
        }
    }

    // sanity test
    for (auto &ns : *nums)
    {
        if (ops->size() != ns.size())
            return -1;
    }

    int i = 0;
    for (auto &op : *ops)
    {
        long c = -1;
        for (auto &numRow : *nums)
        {
            c = op(c, numRow[i]);
        }
        grandSum+=c;
        i++;
    }

    // clean up
    delete nums;
    delete ops;

    return grandSum;
}

// g++ ./main.cpp -o out.exe && ./out.exe
int main()
{    
    // test("Test1", freshIngredientCount("eric_input.txt"), 3l);
    // cout << "Final output: " << freshIngredientCount("input.txt") << endl;

    test("Test1", grandSum("eric_input.txt"), 4277556l);
    cout << "Final output: " << grandSum("input.txt") << endl;
    return 0;
}

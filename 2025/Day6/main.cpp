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


long evaluateSidewaysClm(long(*op)(long, long), vector<vector<string>> rows, int clmIndex)
{
    vector<long>* nums = new vector<long>();
    bool didWork = true;
    for (int i = 0; didWork; i++)
    {
        didWork = false;
        string t = "";
        for (auto r : rows)
        {
            if (i < r[clmIndex].length())
            {
                // cout << "next char '" << r[clmIndex][cIndex] << "'" << endl;
                t += r[clmIndex][i];
                didWork = true;
            }
        }

        if (didWork)
        {
            // cout << "assembled number '" << t << "'" << endl;
            cout << t << " ";
            long l = stol(t);
            nums->push_back(l);
        }
    }

    long result = -1;
    for (auto& n : *nums)
    {
        result = op(result, n);
    }
    cout << result << endl;

    delete nums;

    return result;
}

long grandSum2(const char* fileName)
{
    std::ifstream infile(fileName);

    std::string line;
    vector<string>* numLines = new vector<string>();
    vector<vector<string>>* tokens = new vector<vector<string>>();
    std::vector<long(*)(long, long)>* ops = new std::vector<long(*)(long,long)>();
    long grandSum = 0;

    long (*addPtr)(long, long) = add;
    long (*multPtr)(long, long) = multiply;

    while (std::getline(infile, line))
    {
        if (line.find('+') == std::string::npos)
        {
            numLines->push_back(line);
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
    
    // 3. loop over the individual characters -> if all of the lines' chars are a space then we found a new column

    int prevCol = 0;
    for (int c = 0; c < (*numLines)[0].size(); c++)
    {
        bool allSpaces = true;
        for (int r = 0; r < numLines->size(); r++)
        {
            if ((*numLines)[r][c] != ' ')
            {
                allSpaces = false;
                break;
            }
        }

        if (!allSpaces) continue;

        
    }

    // sanity test
    for (auto &ns : *tokens)
    {
        if (ops->size() != ns.size())
            return -1;
    }

    for (int i = 0; i < ops->size(); i++)
    {
        grandSum += evaluateSidewaysClm((*ops)[i], (*tokens), i);
    }

    // clean up
    delete tokens;
    delete ops;

    return grandSum;
}

// g++ ./main.cpp -o out.exe && ./out.exe
int main()
{    
    // test("Test1", grandSum("eric_input.txt"), 4277556l);
    test("Test1", grandSum2("eric_input.txt"), 3263827l);

    // cout << "Final output: " << grandSum2("input.txt") << endl;
    return 0;
}
